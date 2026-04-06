import { ISemester } from "@/app/types/semester/type";
import { BaseApiService } from "../baseApi/service";

class SemesterService extends BaseApiService {
    constructor() { super('semesters'); }
    public getAll() { return this.get<ISemester[]>(); }
    public getById(id: string) { return this.get<ISemester>(id); }
    public create(data: any) { return this.post<any>("", data).then(res => res.data); }
    public update(id: string, data: any) { return this.put<any>(id, data).then(res => res.data); }
    public deleteSemester(id: string) { return this.deleteBase<any>(id); }
}
export const semesterService = new SemesterService();