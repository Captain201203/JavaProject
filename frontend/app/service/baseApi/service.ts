// src/app/service/baseApi/service.ts
export abstract class BaseApiService {
    protected readonly endpoint: string;

    constructor(resource: string) {
        const apiBase = process.env.NEXT_LOCAL_API_URL || 'http://localhost:8080';
        this.endpoint = `${apiBase}/api/${resource}`;
    }

    protected getHeaders() {
        const token = typeof window !== 'undefined' ? localStorage.getItem("token") : null;
        return {
            'Content-Type': 'application/json',
            ...(token ? { 'Authorization': `Bearer ${token}` } : {})
        };
    }

    protected async get<T>(path: string = ""): Promise<T> {
        const url = path ? `${this.endpoint}/${path}` : this.endpoint;
        const res = await fetch(url, { method: 'GET', headers: this.getHeaders(), cache: 'no-store' });
        return this.handleResponse<T>(res);
    }

    protected async post<T>(path: string = "", data: any): Promise<T> {
        const url = path ? `${this.endpoint}/${path}` : this.endpoint;
        const res = await fetch(url, { method: 'POST', headers: this.getHeaders(), body: JSON.stringify(data) });
        return this.handleResponse<T>(res);
    }

    protected async put<T>(path: string = "", data: any): Promise<T> {
        const url = path ? `${this.endpoint}/${path}` : this.endpoint;
        const res = await fetch(url, { method: 'PUT', headers: this.getHeaders(), body: JSON.stringify(data) });
        return this.handleResponse<T>(res);
    }

    protected async deleteBase<T>(path: string = ""): Promise<T> {
        const url = path ? `${this.endpoint}/${path}` : this.endpoint;
        const res = await fetch(url, { method: 'DELETE', headers: this.getHeaders() });
        return this.handleResponse<T>(res);
    }

    protected async handleResponse<T>(response: Response): Promise<T> {
        if (!response.ok) {
            const error = await response.json().catch(() => ({}));
            throw new Error(error.message || `HTTP Error: ${response.status}`);
        }
        if (response.status === 204) return {} as T;
        return response.json();
    }
}