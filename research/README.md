# Research

Start with the [SoftwareX plan](SoftwareX_Plan.md) for proposed contributions, comparisons and required evidence. The [evaluation plan](Evaluation_Plan.md) explains how RQ1–RQ5 will be measured. The [usability folder](usability/README.md) holds the draft volunteer study: protocol, fictional shop, bilingual tasks, questionnaire and blank templates. The [device plan](../docs/Android_Device_Plan.md) separates compatibility checks from performance measurements.

The [dataset plan](Dataset_Plan.md) covers independent Hisab AI review, file access and protected sales splits. See [participation and privacy](ethics/README.md) for the bilingual forms, blank registers, storage plan and withdrawal process. [KUET review](ethics/KUET.md) is pending. Keep recruitment and collection closed.

Use this directory for reproducible study code, configurations and approved public materials. Follow [the data and license inventory](../docs/Identity_and_Licenses.md) before adding any external source. Keep private records and sealed evaluation examples outside the repository.

## Shared development fixtures

Kotlin and TypeScript read the same synthetic inputs in their [domain tests](../scripts/README.md#isolated-domain-tests).

| File | Covers |
|---|---|
| [arithmetic.csv](fixtures/arithmetic.csv) | Poisha, exact unit conversion, product precision, rounding, overflow and warning thresholds |
| [business-days.csv](fixtures/business-days.csv) | Shop-local cutoffs, calendar deadlines and timezone transitions |
| [low-stock.csv](fixtures/low-stock.csv) | Manual and forecast alerts using base-unit thousandths, including uncounted stock |

See [02.03 domain checks](../docs/Architecture.md#worked-example-for-the-first-preview) and [03.01 test results](../docs/evidence/03.01.md).
