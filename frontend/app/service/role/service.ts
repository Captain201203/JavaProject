// src/app/service/role/service.ts

import { BaseApiService } from "../baseApi/service";
import { IRole } from "@/app/types/role/type";

class RoleService extends BaseApiService {
  constructor() {
    super("roles"); // Kết quả: http://localhost:8080/api/roles
  }

  // Lấy toàn bộ danh sách Role
  public getAll(): Promise<IRole[]> {
    return this.get<IRole[]>(""); 
  }

  // Lấy 1 Role theo ID
  public getById(id: string): Promise<IRole> {
    return this.get<IRole>(id);
  }

  // Tạo mới Role
  public createRole(data: IRole): Promise<IRole> {
    return this.post<IRole>("", data);
  }

  // Cập nhật Role
  public updateRole(id: string, data: IRole): Promise<IRole> {
    return this.put<IRole>(id, data);
  }

  // Xóa Role
  public deleteRole(id: string): Promise<void> {
    return this.deleteBase(id);
  }
}

export const roleService = new RoleService();