import { ISubject } from "@/app/types/subject/type";
import { BaseApiService } from "../baseApi/service";

class SubjectService extends BaseApiService {
    constructor() { super('subjects'); }

    public getAll() { return this.get<ISubject[]>(); }
    public getById(id: string) { return this.get<ISubject>(id); }
    public getByMajor(majorName: string) { return this.get<ISubject[]>(`by-major/${majorName}`); }
    public create(data: Omit<ISubject, '_id'>) { return this.post<ISubject>("", data); }
    public update(id: string, data: Partial<ISubject>) { return this.put<ISubject>(id, data); }
    public deleteSubject(id: string) { return this.deleteBase<any>(id); }
}
export const subjectService = new SubjectService();