import { IClass } from "@/app/types/class/type";
import { BaseApiService } from "../baseApi/service";

class ClassService extends BaseApiService {
    constructor() { super('classes'); }

    public getAll() { return this.get<IClass[]>(); }
    public getById(id: string) { return this.get<IClass>(id); }
    public create(data: IClass) { return this.post<IClass>("", data); }
    public update(id: string, data: Partial<IClass>) { return this.put<IClass>(id, data); }
    public deleteClass(id: string) { return this.deleteBase<void>(id); }

    public countStudentsInClass(classId: string) {
        return this.get<{ classId: string; studentCount: number }>(`${classId}/students/count`);
    }

    public getClassesByTeacher(teacherId: string) {
        return this.get<IClass[]>(`teacher/${teacherId}`);
    }
}
export const classService = new ClassService();