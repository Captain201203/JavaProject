export interface IScore {
    id?: string;          // Đổi từ _id thành id để khớp Backend
    studentId: string;
    subjectId: string;
    subjectName?: string;
    className?: string;
    ex1Score: number;
    ex2Score: number;
    examScore: number;
    finalScore: number;
    gpa?: number;         // Đổi từ GPA thành gpa để khớp Backend
    letterGrade?: string;
    semester: string;
    createdAt?: string;
    updatedAt?: string;
}