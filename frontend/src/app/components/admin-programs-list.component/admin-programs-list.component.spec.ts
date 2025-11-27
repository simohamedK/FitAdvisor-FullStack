import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminProgramsListComponent } from './admin-programs-list.component';

describe('AdminProgramsListComponent', () => {
  let component: AdminProgramsListComponent;
  let fixture: ComponentFixture<AdminProgramsListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminProgramsListComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AdminProgramsListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
