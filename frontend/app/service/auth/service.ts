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

    // HandleResponse sẽ ném lỗi nếu status không phải 2xx, giúp catch ở LoginPage hoạt động
    const response = await this.handleResponse<ILoginResponse>(res);

    if (response && response.role) {
      // Vì Backend chưa trả về JWT, ta dùng accountId làm token tạm thời
      localStorage.setItem("token", response.accountId); 
      localStorage.setItem("user_role", response.role);
      localStorage.setItem("student_session", response.accountId);
    }
    
    return response;
  }

  public logout() {
    localStorage.clear();
    window.location.href = "/login";
  }
}

export const authService = new AuthService();