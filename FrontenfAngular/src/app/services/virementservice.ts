import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class Virementservice {
  constructor(private httpClient:HttpClient) {
  }
  private  apiUrl= "http://localhost:8082/virements/query/virements";

  getVirements():Observable<any[]>{
    return  this.httpClient.get<any[]>(this.apiUrl);
  }
}
