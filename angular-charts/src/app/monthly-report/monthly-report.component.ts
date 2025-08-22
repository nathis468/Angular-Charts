import { Component } from '@angular/core';
import { registerrecord } from '../interface/registerrecord';
import { Chart } from 'angular-highcharts';
import { AnalyticsService } from '../services/analytics.service';

@Component({
  selector: 'app-monthly-report',
  templateUrl: './monthly-report.component.html',
  styleUrls: ['./monthly-report.component.css']
})
export class MonthlyReportComponent {

  constructor(private analyticsService: AnalyticsService) { }

  registerRecord: registerrecord[] = [];
  chart: Chart = new Chart();
  
  ngOnInit() {
    this.analyticsService.getCityRegistration().subscribe({
      next: (response) => {
        this.registerRecord = response; 
        
        this.chart = new Chart({
          chart: {
            type: 'pie',
            height: 700
          },
          title: {
            text: 'City wise Registration'
          },
          series: [
            {
              type: 'pie',
              showInLegend: false,
              data: 
                this.registerRecord.map(item => ({
                  name: item.city,
                  y: item.count
                }))
            }
          ],
          credits: {
            enabled: false
          }
        });
      }

    })
  }

}
