import { Component, OnInit, TemplateRef, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { NgbModal, NgbModalRef, NgbModalModule } from '@ng-bootstrap/ng-bootstrap';
import { EmployeeService } from '../../services/employee.service';
import { Employee } from '../../models/employee';

@Component({
  selector: 'app-employee-list',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule, NgbModalModule],
  templateUrl: './employee-list.component.html',
  styleUrls: ['./employee-list.component.scss']
})
export class EmployeeListComponent implements OnInit {
  employees: Employee[] = [];
  searchName = '';
  searchDept = '';
  loading = false;

  form!: FormGroup;
  selectedEmployee?: Employee;
  modalRef?: NgbModalRef;

  @ViewChild('employeeModal') employeeModal!: TemplateRef<any>;
  @ViewChild('deleteModal') deleteModal!: TemplateRef<any>;

  constructor(
    private empService: EmployeeService,
    private fb: FormBuilder,
    private modalService: NgbModal
  ) {}

  ngOnInit(): void {
    this.loadEmployees();

    this.form = this.fb.group({
      name: ['', Validators.required],
      department: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      joinDate: ['', Validators.required]
    });
  }

  loadEmployees() {
    this.loading = true;
    this.empService.list().subscribe({
      next: (data) => {
        this.employees = data;
        this.loading = false;
      },
      error: () => {
        this.employees = [];
        this.loading = false;
      }
    });
  }

  search() {
    if (!this.searchName?.trim() && !this.searchDept?.trim()) return;

    this.loading = true;
    this.empService.search(this.searchDept, this.searchName).subscribe({
      next: (data) => {
        this.employees = data;
        this.loading = false;
      },
      error: () => {
        this.employees = [];
        this.loading = false;
      }
    });
  }

  clear() {
    this.searchDept = '';
    this.searchName = '';
    this.loadEmployees();
  }

  openAddModal() {
    this.selectedEmployee = undefined;
    this.form.reset();
    this.modalRef = this.modalService.open(this.employeeModal, { centered: true, size: 'lg' });
  }

  openEditModal(emp: Employee) {
    this.selectedEmployee = emp;
    this.form.patchValue(emp);
    this.modalRef = this.modalService.open(this.employeeModal, { centered: true, size: 'lg' });
  }

  openDeleteModal(emp: Employee) {
    this.selectedEmployee = emp;
    this.modalRef = this.modalService.open(this.deleteModal, { centered: true });
  }

  save() {
    if (this.form.invalid) return;

    const emp: Employee = this.form.value;

    if (this.selectedEmployee) {
      this.empService.update(this.selectedEmployee.id!, emp).subscribe(() => {
        this.loadEmployees();
        this.modalRef?.close();
      });
    } else {
      this.empService.create(emp).subscribe(() => {
        this.loadEmployees();
        this.modalRef?.close();
      });
    }
  }

  confirmDelete() {
    if (!this.selectedEmployee) return;

    this.empService.delete(this.selectedEmployee.id!).subscribe(() => {
      this.loadEmployees();
      this.modalRef?.close();
    });
  }
}