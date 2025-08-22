import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment.development';
import { HttpClient, HttpParams } from '@angular/common/http';
import { registerrecord } from '../interface/registerrecord';
import { daywise } from '../interface/daywiserecord';
import { registerhour } from '../interface/registerhour';
import { geolocation } from '../interface/geolocation';
import { monthlyregisterrecord } from '../interface/monthlyregisterrecord';
import { loginrecord } from '../interface/loginrecord';

@Injectable({
  providedIn: 'root'
})
export class AnalyticsService {

  constructor(private http: HttpClient) { }

  getYearlyReport(selectedDate: number): Observable<monthlyregisterrecord[]>{
    return this.http.get<monthlyregisterrecord[]>(`${environment.analysisUrl}/yearlyregisterrecord?selectedYear=${selectedDate}`);
  }

  getCityRegistration(): Observable<registerrecord[]>{
    return this.http.get<registerrecord[]>(`${environment.analysisUrl}/registerrecord`);
  }

  getDayWiseReport(date: Date | null): Observable<loginrecord[]> {

    let params = new HttpParams();

    if (date !== null) {
      params = params.set('date', date.toISOString());
    }
    
    return this.http.get<loginrecord[]>(`${environment.analysisUrl}/daywiserecord`, {params});
  }

  getGeoRecord() {
    return this.http.get<geolocation[]>(`${environment.analysisUrl}/georecord`);
  }
}
