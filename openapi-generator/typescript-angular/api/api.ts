export * from './submitTaxForms.service';
import { SubmitTaxFormsService } from './submitTaxForms.service';
export * from './taxForms.service';
import { TaxFormsService } from './taxForms.service';
export const APIS = [SubmitTaxFormsService, TaxFormsService];
