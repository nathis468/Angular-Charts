import { Component, Input } from '@angular/core';
import { AnalyticsService } from '../services/analytics.service';
import { Chart } from 'angular-highcharts';
import { loginrecord } from '../interface/loginrecord';

@Component({
  selector: 'app-day-wise-bar-chart',
  templateUrl: './day-wise-bar-chart.component.html',
  styleUrls: ['./day-wise-bar-chart.component.css']
})
export class DayWiseBarChartComponent {

  constructor(private analyticsService: AnalyticsService) {}
 
  @Input() selectedDate: Date | null = new Date();

  chart: Chart = new Chart();

  loginRecord: loginrecord[] = [];

  ngOnChanges() {

    this.analyticsService.getDayWiseReport(this.selectedDate).subscribe({
      next: (response) => {
        this.loginRecord = response;
      },
      complete: () => {
        this.mapChart();
      }
    })
  }

  mapChart() {
    this.chart = new Chart({
      chart: {
        type: 'line',
        height: 400,
      },
      title: {
        text: 'Login Durations'
      },
      xAxis: {
        categories: this.loginRecord.map(item => `hour ${item.hour.toString()}`)
      },
      yAxis: {
        title: {
          text: 'Total Login'
        }
      },
      series: [
        {
          type: 'line',
          showInLegend: false,
          data: this.loginRecord.map(item => item.count)
        }
      ],
      credits: {
        enabled: false
      }
    });

  }
}
