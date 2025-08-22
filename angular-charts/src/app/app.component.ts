import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'angular-charts';

  selectedDate: Date | null= new Date();

  dateChange(event: Event) {
    this.selectedDate = (event.target as HTMLInputElement).valueAsDate;
  }
}
