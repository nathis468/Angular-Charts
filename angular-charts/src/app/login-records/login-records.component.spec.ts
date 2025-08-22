import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LoginRecordsComponent } from './login-records.component';

describe('LoginRecordsComponent', () => {
  let component: LoginRecordsComponent;
  let fixture: ComponentFixture<LoginRecordsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ LoginRecordsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(LoginRecordsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
