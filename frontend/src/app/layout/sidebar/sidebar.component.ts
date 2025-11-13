import { CommonModule } from '@angular/common';
import { Component, EventEmitter, Input, OnInit, Output } from '@angular/core';
import { RouterModule } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-sidebar',
  standalone: true,
  imports: [CommonModule,RouterModule,MatIconModule],
  templateUrl: './sidebar.component.html',
  styleUrl: './sidebar.component.scss'
})
export class SidebarComponent{
  @Input() isOpen = false;
  @Output() toggle = new EventEmitter<void>();

  constructor(){}

  onHamburgerClick(event: Event) {
    const btn = event.target as HTMLElement;
    const sidebar = document.querySelector('.sidebar');
    this.toggle.emit();
  
    if (sidebar) {
      sidebar.classList.toggle('open');
  
      if (sidebar.classList.contains('open')) {
        btn.classList.replace('bx-menu', 'bx-menu-alt-right');
      } else {
        btn.classList.replace('bx-menu-alt-right', 'bx-menu');
      }
    }
  }
  
}
