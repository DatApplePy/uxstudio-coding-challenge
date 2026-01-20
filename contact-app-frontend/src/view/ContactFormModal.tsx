import { type Contact, type ContactFormRequest, createContact, updateContact } from '../api/contacts.ts';
import { useMutation, useQueryClient } from '@tanstack/react-query';
import { useEffect, useMemo, useRef, useState } from 'react';
import { uploadImage } from '../api/storage.ts';
import * as React from 'react';
import { RefreshCw, Trash2, Upload, X } from 'lucide-react';
import type { ApiError } from '../api/http.ts';

type Props = {
	open: boolean;
	contact: Contact | null;
	onClose: () => void;
};

function ContactFormModal({ open, contact, onClose }: Props) {
	const [name, setName] = useState('');
	const [phone, setPhone] = useState('');
	const [email, setEmail] = useState('');
	const [existingImageKey, setExistingImageKey] = useState<string | null>(null);
	const [imageFile, setImageFile] = useState<File | null>(null);
	const [error, setError] = useState<string | null>(null);

	const queryClient = useQueryClient();
	const isEdit = !!contact;
	const title = isEdit ? 'Edit contact' : 'Add new contact';
	const fileInput = useRef<HTMLInputElement | null>(null);
	const monogram = name
		.split(' ')
		.map((word) => word[0])
		.join('');

	const previewUrl = useMemo(() => {
		if (!imageFile) return null;
		return URL.createObjectURL(imageFile);
	}, [imageFile]);

	useEffect(() => {
		return () => {
			if (previewUrl) URL.revokeObjectURL(previewUrl);
		};
	}, [previewUrl]);

	useEffect(() => {
		if (!open) return;
		// eslint-disable-next-line react-hooks/set-state-in-effect
		setError(null);
		setName(contact?.name ?? '');
		setPhone(contact?.phone ?? '');
		setEmail(contact?.email ?? '');
		setExistingImageKey((contact?.imageKey ?? null) as string | null);
		setImageFile(null);
	}, [open, contact]);

	useEffect(() => {
		if (!open) return;
		function onKeyDown(e: KeyboardEvent) {
			if (e.key === 'Escape') onClose();
		}
		window.addEventListener('keydown', onKeyDown);
		return () => window.removeEventListener('keydown', onKeyDown);
	}, [open, onClose]);

	const createMutation = useMutation({
		mutationFn: (req: ContactFormRequest) => createContact(req),
		onSuccess: async () => {
			await queryClient.invalidateQueries({ queryKey: ['contacts'] });
			onClose();
		},
		onError: (e: ApiError) => setError(e.body.message),
	});

	const updateMutation = useMutation({
		mutationFn: ({ id, req }: { id: number; req: ContactFormRequest }) => updateContact(id, req),
		onSuccess: async () => {
			await queryClient.invalidateQueries({ queryKey: ['contacts'] });
			onClose();
		},
		onError: (e: ApiError) => setError(e.body.message),
	});

	const uploadMutation = useMutation({
		mutationFn: (file: File) => uploadImage(file),
		onError: (e: ApiError) => setError(e.body.message),
	});

	const isBusy = createMutation.isPending || updateMutation.isPending || uploadMutation.isPending;

	async function handleSubmit(e: React.FormEvent) {
		e.preventDefault();
		setError(null);

		let imageKey: string | null = existingImageKey;

		if (imageFile) {
			const res = await uploadMutation.mutateAsync(imageFile);
			imageKey = res.imageKey;
		}

		const req: ContactFormRequest = {
			name: name.trim(),
			phone: phone.trim(),
			email: email.trim(),
			imageKey: imageKey ?? null,
		};

		if (isEdit && contact) {
			await updateMutation.mutateAsync({ id: contact.id, req });
		} else {
			await createMutation.mutateAsync(req);
		}
	}

	if (!open) return null;

	return (
		<div
			className={'fixed inset-0 z-50 flex items-center justify-center bg-black/60 p-6'}
			onMouseDown={(e) => {
				if (e.target === e.currentTarget) onClose();
			}}
		>
			<div className={'w-full max-w-xl rounded-2xl bg-neutral-900 p-6 shadow-2xl'}>
				<div className={'flex items-center justify-between'}>
					<h2>{title}</h2>
					<button onClick={onClose} className={'cursor-pointer rounded-xl p-2 hover:bg-neutral-800'} aria-label="Close">
						<X />
					</button>
				</div>

				<form onSubmit={handleSubmit} className={'mt-6 flex flex-col gap-4'}>
					<div className={'flex items-center justify-center'}>
						<div className={'relative'}>
							<div className={'h-64 w-64 overflow-hidden rounded-full bg-neutral-800'}>
								{existingImageKey ? (
									<img className={'h-full w-full object-cover'} src={'/images/' + existingImageKey} alt="Preview" />
								) : previewUrl ? (
									<img className={'h-full w-full object-cover'} src={previewUrl} alt="Contact" />
								) : (
									<div className={'flex h-full w-full items-center justify-center text-8xl!'}>{monogram}</div>
								)}
							</div>
							<input
								type="file"
								onChange={(ev) => {
									const uploadedFile = ev.target.files?.[0];
									if (uploadedFile) {
										setImageFile(uploadedFile);
									}
								}}
								accept=".png,.jpg,.jpeg,.gif"
								disabled={isBusy}
								ref={fileInput}
								className={'hidden'}
							/>
							<button
								type="button"
								disabled={isBusy}
								onClick={() => fileInput.current?.click()}
								className={
									'absolute top-0 right-0 cursor-pointer rounded-full bg-neutral-800 p-4 shadow-[-2px_2px_10px] shadow-black hover:bg-neutral-700 disabled:opacity-60'
								}
							>
								{existingImageKey || imageFile ? <RefreshCw className={'h-8 w-8'} /> : <Upload className={'h-8 w-8'} />}
							</button>
							{(existingImageKey || imageFile) && (
								<button
									type="button"
									disabled={isBusy}
									onClick={() => {
										setImageFile(null);
										setExistingImageKey(null);
									}}
									className={
										'absolute right-0 bottom-0 cursor-pointer rounded-full bg-neutral-800 p-4 shadow-[-2px_-2px_10px] shadow-black hover:bg-neutral-700 disabled:opacity-60'
									}
								>
									<Trash2 className={'h-8 w-8'} />
								</button>
							)}
						</div>
					</div>

					<div className={'grid grid-cols-1 gap-3'}>
						<div>
							<label htmlFor={'name'} className={'message'}>
								Name
							</label>
							<input
								name="name"
								autoFocus
								disabled={isBusy}
								value={name}
								// required
								onChange={(e) => setName(e.target.value)}
								className={'mt-1 w-full rounded-xl bg-neutral-800 px-4 py-3 ring-neutral-700 outline-none focus:ring-2'}
							/>
						</div>
						<div>
							<label htmlFor={'phone'} className={'message'}>
								Phone
							</label>
							<input
								type="tel"
								name="phone"
								disabled={isBusy}
								value={phone}
								// required
								onChange={(e) => setPhone(e.target.value)}
								className={'mt-1 w-full rounded-xl bg-neutral-800 px-4 py-3 ring-neutral-700 outline-none focus:ring-2'}
							/>
						</div>
						<div>
							<label htmlFor={'email'} className={'message'}>
								Email
							</label>
							<input
								type="email"
								name="email"
								disabled={isBusy}
								value={email}
								// required
								onChange={(e) => setEmail(e.target.value)}
								className={'mt-1 w-full rounded-xl bg-neutral-800 px-4 py-3 ring-neutral-700 outline-none focus:ring-2'}
							/>
						</div>
					</div>

					{error && <div className={'rounded-xl bg-red-900/40 px-4 py-3 text-sm'}>{error}</div>}

					<div className={'mt-2 flex items-center justify-end gap-4'}>
						<button
							type="button"
							disabled={isBusy}
							onClick={onClose}
							className={'cursor-pointer rounded-xl bg-neutral-800 px-4 py-2 hover:bg-neutral-700 disabled:opacity-60'}
						>
							Cancel
						</button>
						<button
							type="submit"
							disabled={isBusy}
							className={
								'cursor-pointer rounded-xl bg-neutral-300 px-4 py-2 text-neutral-900! hover:bg-neutral-100 disabled:opacity-60'
							}
						>
							{isBusy ? 'Saving...' : 'Save'}
						</button>
					</div>
				</form>
			</div>
		</div>
	);
}

export default ContactFormModal;
