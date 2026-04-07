import { IMajor } from "../../types/major/type";
import { BaseApiService } from "../baseApi/service";

class MajorService extends BaseApiService {
    constructor() { super('majors'); }
    public getAll() { return this.get<IMajor[]>(); }
    public getById(id: string) { return this.get<IMajor>(id); }
    public create(data: any) { return this.post<IMajor>("", data); }
    public update(id: string, data: any) { return this.put<IMajor>(id, data); }
    public deleteMajor(id: string) { return this.deleteBase<any>(id); }
}

export const majorService = new MajorService();