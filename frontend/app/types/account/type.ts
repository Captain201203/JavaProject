// src/app/types/account/type.ts
export interface IAccount {
    accountId: string;
    username: string;
    email: string;
    roleId: string; // ✨ Đổi/Thêm trường này thay vì chỉ để 'role'
    roleDetails?: any; // Dùng để chứa thông tin Role nạp kèm
}