import { testProviders } from '../../../test-providers';
import { ComponentFixture, TestBed } from '@angular/core/testing';

import { WhyZestrovaComponent } from './why-zestrova.component';

describe('WhyZestrovaComponent', () => {
  let component: WhyZestrovaComponent;
  let fixture: ComponentFixture<WhyZestrovaComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({providers: testProviders,
      imports: [WhyZestrovaComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(WhyZestrovaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
