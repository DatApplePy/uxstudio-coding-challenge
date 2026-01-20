import { api } from './http';

export type Contact = {
	id: number;
	name: string;
	phone: string;
	email: string;
	imageKey?: string | null;
};

export type ContactList = {
	contacts: Contact[];
};

export type ContactFormRequest = {
	name: string;
	phone: string;
	email: string;
	imageKey?: string | null;
};

export type ContactFormResponse = {
	id: number;
	name: string;
	phone: string;
	email: string;
	imageKey?: string | null;
};

export function getContacts() {
	return api<ContactList>('/contacts');
}

export function createContact(req: ContactFormRequest) {
	return api<ContactFormResponse>('/contacts', {
		method: 'POST',
		headers: { 'Content-Type': 'application/json' },
		body: JSON.stringify(req),
	});
}

export function updateContact(id: number, req: ContactFormRequest) {
	return api<ContactFormResponse>(`/contacts/${id}`, {
		method: 'PUT',
		headers: { 'Content-Type': 'application/json' },
		body: JSON.stringify(req),
	});
}

export function deleteContact(id: number) {
	return api<void>(`/contacts/${id}`, { method: 'DELETE' });
}
