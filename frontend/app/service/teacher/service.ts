import { ITeacher } from "@/app/types/teacher/type";
import { BaseApiService } from "../baseApi/service";

class TeacherService extends BaseApiService {
    constructor() { super('teachers'); }
    public getAll() { return this.get<ITeacher[]>(); }
    public getById(id: string) { return this.get<ITeacher>(id); }
    public create(data: any) { return this.post<ITeacher>("", data); }
    public update(id: string, data: any) { return this.put<ITeacher>(id, data); }
    public deleteTeacher(id: string) { return this.deleteBase<any>(id); }
}

export const teacherService = new TeacherService();