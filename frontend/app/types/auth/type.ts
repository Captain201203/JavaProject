export interface ILoginResponse {
  accountId: string;
  username: string; // Khớp với trường userName ở Backend
  role: 'ADMIN' | 'TEACHER' | 'STUDENT';
  // Password trả về null nên không cần định nghĩa hoặc để optional
}