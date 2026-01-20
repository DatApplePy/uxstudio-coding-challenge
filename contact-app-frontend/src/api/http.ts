class FieldError {
	field: string;
	message: string;

	constructor(field: string, message: string) {
		this.field = field;
		this.message = message;
	}
}

class ErrorResponse {
	message: string;
	errors?: FieldError[];

	constructor(message: string, errors?: FieldError[]) {
		this.message = message;
		this.errors = errors;
	}
}

export class ApiError extends Error {
	status: number;
	body: ErrorResponse;

	constructor(status: number, body: ErrorResponse) {
		super();
		this.status = status;
		this.body = body;
	}
}

export async function api<T>(path: string, init?: RequestInit): Promise<T> {
	const res = await fetch(path, {
		...init,
		headers: {
			...(init?.headers ?? {}),
		},
	});

	if (!res.ok) {
		const body = (await res.json()) as ErrorResponse;
		throw new ApiError(res.status, body);
	}

	if (res.status === 204) return undefined as T;

	return (await res.json()) as T;
}
