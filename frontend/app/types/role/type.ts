// src/app/types/role/type.ts

export interface IRole {
  roleId?: string;      // ID từ MongoDB
  roleName: string;    // Tên hiển thị (VD: Giảng viên)
  roleType: string;    // Mã định danh (VD: TEACHER)
  description?: string; // Mô tả thêm
}