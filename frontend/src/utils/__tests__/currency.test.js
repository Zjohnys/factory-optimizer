import { describe, expect, it } from 'vitest';
import { toCurrency } from '../currency';

describe('toCurrency', () => {
  it('formats value with 2 decimals', () => {
    expect(toCurrency(25)).toBe('25.00');
    expect(toCurrency('19.9')).toBe('19.90');
  });
});
