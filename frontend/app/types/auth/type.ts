export interface ILoginResponse {
  token: string;      // ✨ BẮT BUỘC: Phải có trường này để lưu JWT
  accountId: string;
  username: string;   
  role: 'ADMIN' | 'TEACHER' | 'STUDENT';
  // password?: string; // Có thể để optional hoặc bỏ qua vì Backend trả về null
}