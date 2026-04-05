// src/app/service/auth/service.ts

import { BaseApiService } from "../baseApi/service";
import { ILoginResponse } from "@/app/types/auth/type";

class AuthService extends BaseApiService {
  constructor() {
    super('auth'); 
  }

  public async login(data: any): Promise<ILoginResponse> {
  const res = await fetch(`${this.endpoint}/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data),
  });

  const response = await this.handleResponse<ILoginResponse>(res);

  if (response) {
    // ✨ SỬA LẠI: Lấy đúng response.token (JWT) lưu vào localStorage
    if (response.token) {
      localStorage.setItem("token", response.token);
    }
    
    if (response.role) {
      localStorage.setItem("user_role", response.role);
    }

    if (response.accountId) {
      localStorage.setItem("student_session", response.accountId);
      localStorage.setItem("user_username", response.username); // Lưu thêm để hiển thị lời chào
    }
  }
  
  return response;
}

  public logout() {
    localStorage.clear();
    window.location.href = "/login";
  }
}

export const authService = new AuthService();