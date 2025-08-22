import { Component, ElementRef, OnInit } from '@angular/core';
import Highcharts from 'highcharts/highmaps';
import worldMap from "@highcharts/map-collection/custom/world.geo.json";
import { AnalyticsService } from '../services/analytics.service';
import { geolocation } from '../interface/geolocation';

@Component({
  selector: 'app-map-chart',
  template: '<div id="mapContainer" style="height: 800px; margin-top: 20px; margin-bottom: 20px"></div>',
})
export class MapChartComponent implements OnInit {

  constructor(private elementRef: ElementRef, private analyticsService: AnalyticsService) { }

  chartData: geolocation[] = [];

  ngOnInit() {  
    this.analyticsService.getGeoRecord().subscribe({
      next: (response) => {
        this.chartData = response.map((item: geolocation) => ({ 
          city: item.city,
          lat: item.lat,
          lon: item.lon,
        }));

        this.initializeMapChart();
      },
      error: (error) => {
        console.error('Error fetching data:', error);
      }
    });
  }

  initializeMapChart() {
    Highcharts.mapChart('mapContainer', {
      chart: {
        map: worldMap
      },
      title: {
        text: 'Highmaps basic lat/lon demo'
      },
      accessibility: {
        description: 'Map where city locations have been defined using latitude/longitude.'
      },
      mapNavigation: {
        enabled: true
      },
      tooltip: {
        headerFormat: '',
        pointFormat: '<b>{point.name}</b><br>lat: {point.lat}, lon: {point.lon}'
      },
      series: [{
        type: 'map',
        name: 'Great Britain',
        borderColor: '#A0A0A0',
        nullColor: 'rgba(200, 200, 200, 0.3)',
        showInLegend: false
      }, 
      {
        name: 'Separators',
        type: 'mapline',
        nullColor: '#707070',
        showInLegend: false,
        enableMouseTracking: false,
        accessibility: {
          enabled: false
        }
      },
      {
        type: 'mappoint',
        name: 'Geo Point Map',
        accessibility: {
          point: {
            valueDescriptionFormat: 'lat: {point.lat:.2f}, lon: {point.lon:.2f}'
          }
        },
        // data: this.chartData

        data: this.chartData.map(item => ({
          name: item.city,
          lat: item.lat,
          lon: item.lon
        }))
      }]
    });
  }
}
