import { IStudent } from "@/app/types/student/type";
import { BaseApiService } from "../baseApi/service";

class StudentService extends BaseApiService {
    constructor() { super('students'); }

    public getAll() { return this.get<IStudent[]>(); }

    public getByClass(classId: string) {
        if (!classId) return Promise.resolve([]);
        return this.get<IStudent[]>(`by-class/${encodeURIComponent(classId)}`);
    }

    public getById(studentId: string) { return this.get<IStudent>(studentId); }

    public create(data: Omit<IStudent, '_id'>) { return this.post<IStudent>("", data); }

    public update(studentId: string, data: Partial<IStudent>) { return this.put<IStudent>(studentId, data); }

    public deleteStudent(studentId: string) { return this.deleteBase<any>(studentId); }
}
export const studentService = new StudentService();