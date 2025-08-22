import { Component, OnInit } from '@angular/core';
import { Chart } from 'angular-highcharts';
import { AnalyticsService } from '../services/analytics.service';
import { monthlyregisterrecord } from '../interface/monthlyregisterrecord';

@Component({
  selector: 'app-login-records',
  templateUrl: './login-records.component.html',
  styleUrls: ['./login-records.component.css']
})
export class LoginRecordsComponent implements OnInit {

  constructor(private analyticsService: AnalyticsService) { }

  registerRecord: monthlyregisterrecord[] = [];
  chart: Chart = new Chart();

  years: number[] = [2024,2023,2022,2021,2020,2019];
  selectedDate: number = 2024;

  optionChanges(event: Event) {
    this.selectedDate = parseInt((event.target as HTMLSelectElement).value);
    this.apiCall();
  }
  
  ngOnInit() {
    this.apiCall();
  }

  apiCall() {
    this.analyticsService.getYearlyReport(this.selectedDate).subscribe({
      next: (response) => {
        this.registerRecord = response;        
        this.mapChart();
      }
    })
  }

  mapChart() {
    this.chart = new Chart({
      chart: {
        type: 'column',
        height: 400,
      },
      title: {
        text: 'Register Records'
      },
      xAxis: {
        categories: this.registerRecord.map(item => item.month)
      },
      yAxis: {
        title: {
          text: 'Total Register Per Year'
        }
      },
      series: [
        {
          type: 'column',
          showInLegend: false,
          data: this.registerRecord.map(item => item.count)
        }
      ],
      credits: {
        enabled: false
      }
    });

  }
}
