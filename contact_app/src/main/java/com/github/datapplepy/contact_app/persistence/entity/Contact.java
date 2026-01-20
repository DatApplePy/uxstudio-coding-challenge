package com.github.datapplepy.contact_app.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.validator.constraints.UUID;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class Contact {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank
  private String name;
  @NotNull
  @Pattern(regexp = "(\\+36|0036|06)?-?\\d{1,2}-?\\d{3}-?\\d{3,4}")
  @Column(unique = true)
  private String phone;
  @NotNull
  @Email
  @Column(unique = true)
  private String email;
  @Pattern(
      regexp = "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}\\.(?:png|jpg|jpeg|gif)")
  @Column(unique = true)
  private String imageKey;
  @NotNull
  private Instant createdAt;
  @NotNull
  private Instant updatedAt;

  @PrePersist
  private void createdAt() {
    Instant now = Instant.now().truncatedTo(ChronoUnit.MILLIS);
    createdAt = now;
    updatedAt = now;
  }

  @PreUpdate
  private void updatedAt() {
    updatedAt = Instant.now().truncatedTo(ChronoUnit.MILLIS);
  }
}
