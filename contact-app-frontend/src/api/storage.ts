import { api } from './http';

export type UploadImageResponse = {
	imageKey: string;
};

export function uploadImage(file: File) {
	const form = new FormData();
	form.append('file', file);

	return api<UploadImageResponse>('/storage', {
		method: 'POST',
		body: form,
	});
}
