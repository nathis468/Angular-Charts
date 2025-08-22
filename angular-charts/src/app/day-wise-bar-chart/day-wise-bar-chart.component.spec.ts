import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DayWiseBarChartComponent } from './day-wise-bar-chart.component';

describe('DayWiseBarChartComponent', () => {
  let component: DayWiseBarChartComponent;
  let fixture: ComponentFixture<DayWiseBarChartComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ DayWiseBarChartComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DayWiseBarChartComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
