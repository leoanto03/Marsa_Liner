<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.vat-breakup-modal-wide .modal-dialog {
    width: 95vw;
    max-width: 95vw;
}
.vat-breakup-modal-wide .modal-body {
    max-height: 75vh;
    overflow-y: auto;
}
.vat-link {
    color: #1a56c4 !important;
    cursor: pointer;
    text-decoration: none;
}
.vat-link:hover {
    color: #1a56c4 !important;
    text-decoration: underline;
}
</style>
<div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
        <%@include file="/views/layout/panel-header-form.jsp"%>
        <input type="hidden" value="${form_code}" id="form_code_id">
        <div class="panel-body">
            <form class="form-horizontal" name="vatSearchForm">
                <div class="row">
                    <div class="col-sm-10 col-sm-offset-1">
                        <div class="row text-center" style="display: flex; align-items: flex-end; justify-content: center;">

                            <!-- Company -->
                            <div class="col-sm-4" style="padding: 0 20px;">
                                <div class="form-group">
                                    <label class="control-label">
                                        Company <span style="color: red;">*</span>
                                    </label>
                                    <selectivity list="companyList"
                                                 property="vat.companyCode"
                                                 id="companyCode"
                                                 name="companyCode"
                                                 ng-model="vat.companyCode"
                                                 validation="required">
                                    </selectivity>
                                </div>
                            </div>

                            <!-- Month / Year -->
                            <div class="col-sm-4" style="padding: 0 20px;">
                                <div class="form-group">
                                    <label class="control-label">
                                        Month/Year <span style="color: red;">*</span>
                                    </label>
                                    <multiselectivity list="yearMonthList"
                                                      property="vat.monthYear"
                                                      id="monthYear"
                                                      name="monthYear"
                                                      ng-model="vat.monthYear">
                                    </multiselectivity>
                                </div>
                            </div>

                            <!-- Search Button -->
                            <div class="col-sm-3" style="padding: 0 20px; margin-bottom: 14px;">
                                <button type="button"
                                        class="btn btn-primary btn-block"
                                        ng-click="searchVatReport()"
                                        ng-disabled="!vat.companyCode || !vat.monthYear || !vat.monthYear.length"
                                        style="padding: 7px 24px;">
                                    <i class="fa fa-search"></i> Search
                                </button>
                            </div>

                        </div>
                    </div>
                </div>
            </form>

            <div ng-show="reportData" style="margin-top: 20px;">

                <!-- VAT on Sales and all other Outputs -->
                <div style="font-weight: bold; margin-bottom: 6px;">VAT on Sales and all other Outputs</div>
                <table class="table table-bordered table-condensed" style="font-size: 12px;">
                    <thead>
                        <tr style="background: #4a6e99; color: #fff;">
                            <th style="width: 40px;"></th>
                            <th></th>
                            <th style="width: 160px; text-align: center;">Amount </th>
                            <th style="width: 160px; text-align: center;">VAT Amount </th>
                            <th style="width: 140px; text-align: center;">Adjustment </th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr><td>1a</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersAbuDhabiAED)" ng-click="openVatBreakup('ABUDHABI','Standard Supply - Abu Dhabi')">Standard Supply - Abu Dhabi</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersAbuDhabiAED)">Standard Supply - Abu Dhabi</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersAbuDhabiAED)" ng-click="openVatBreakup('ABUDHABI','Standard Supply - Abu Dhabi')">{{fmt(reportData.stdRatedSuppilersAbuDhabiAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersAbuDhabiAED)">{{fmt(reportData.stdRatedSuppilersAbuDhabiAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdRatedSuppilersAbuDhabiVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>1b</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersDubaiAED)" ng-click="openVatBreakup('DUBAI','Standard Supply - Dubai')">Standard Supply - Dubai</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersDubaiAED)">Standard Supply - Dubai</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersDubaiAED)" ng-click="openVatBreakup('DUBAI','Standard Supply - Dubai')">{{fmt(reportData.stdRatedSuppilersDubaiAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersDubaiAED)">{{fmt(reportData.stdRatedSuppilersDubaiAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdRatedSuppilersDubaiVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>1c</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersSharjahAED)" ng-click="openVatBreakup('SHARJAH','Standard Supply - Sharjah')">Standard Supply - Sharjah</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersSharjahAED)">Standard Supply - Sharjah</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersSharjahAED)" ng-click="openVatBreakup('SHARJAH','Standard Supply - Sharjah')">{{fmt(reportData.stdRatedSuppilersSharjahAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersSharjahAED)">{{fmt(reportData.stdRatedSuppilersSharjahAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdRatedSuppilersSharjahVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>1d</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersAjmanAED)" ng-click="openVatBreakup('AJMAN','Standard Supply - Ajman')">Standard Supply - Ajman</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersAjmanAED)">Standard Supply - Ajman</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersAjmanAED)" ng-click="openVatBreakup('AJMAN','Standard Supply - Ajman')">{{fmt(reportData.stdRatedSuppilersAjmanAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersAjmanAED)">{{fmt(reportData.stdRatedSuppilersAjmanAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdRatedSuppilersAjmanVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>1e</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersUmmAlQuwainAED)" ng-click="openVatBreakup('UAQ','Standard Supply - U A Q')">Standard Supply - U A Q</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersUmmAlQuwainAED)">Standard Supply - U A Q</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersUmmAlQuwainAED)" ng-click="openVatBreakup('UAQ','Standard Supply - U A Q')">{{fmt(reportData.stdRatedSuppilersUmmAlQuwainAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersUmmAlQuwainAED)">{{fmt(reportData.stdRatedSuppilersUmmAlQuwainAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdRatedSuppilersUmmAlQuwainVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>1f</td><td>Standard Supply - R A K</td>
                            <td class="text-right">0.00</td>
                            <td class="text-right">0.00</td>
                            <td></td></tr>
                        <tr><td>1g</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersFujairahAED)" ng-click="openVatBreakup('FUJAIRAH','Standard Supply - Fujairah')">Standard Supply - Fujairah</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersFujairahAED)">Standard Supply - Fujairah</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedSuppilersFujairahAED)" ng-click="openVatBreakup('FUJAIRAH','Standard Supply - Fujairah')">{{fmt(reportData.stdRatedSuppilersFujairahAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdRatedSuppilersFujairahAED)">{{fmt(reportData.stdRatedSuppilersFujairahAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdRatedSuppilersFujairahVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>1h</td><td>Standard Supply - Others</td>
                            <td class="text-right">{{fmt(0.0)}}</td>
                            <td class="text-right">{{fmt(0.0)}}</td>
                            <!-- Moved this Values to Standard Supply Dubai As Per Kausalya Adivised on 25/05/26 = 03:01 <td class="text-right">{{fmt(reportData.stdRatedSuppilersOthresAED)}}</td>
                            <td class="text-right">{{fmt(reportData.stdRatedSuppilersOthersVatAmount)}}</td> -->
                            <td></td></tr>
                        <tr><td>2</td><td>RCM Supplies</td>
                            <td class="text-right">{{fmt(reportData.stdReverseChargeAED)}}</td>
                            <td class="text-right">{{fmt(reportData.stdReverseChargeVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>3</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdZeroChargeAED)" ng-click="openVatBreakup('ZR','Zero Rated Supplies')">Zero Rated Supplies</a>
                            <span ng-if="!hasAmount(reportData.stdZeroChargeAED)">Zero Rated Supplies</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdZeroChargeAED)" ng-click="openVatBreakup('ZR','Zero Rated Supplies')">{{fmt(reportData.stdZeroChargeAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdZeroChargeAED)">{{fmt(reportData.stdZeroChargeAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdZeroChargeVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>4</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdOutAED)" ng-click="openVatBreakup('OS','Supplies to and in other GCC')">Supplies to and in other GCC</a>
                            <span ng-if="!hasAmount(reportData.stdOutAED)">Supplies to and in other GCC</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdOutAED)" ng-click="openVatBreakup('OS','Supplies to and in other GCC')">{{fmt(reportData.stdOutAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdOutAED)">{{fmt(reportData.stdOutAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdOutVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>5</td><td>Exempt Supplies</td>
                            <td class="text-right">0.00</td><td class="text-right">0.00</td><td></td></tr>
                        <tr><td>6</td><td>Import VAT</td>
                            <td></td><td></td><td></td></tr>
                        <tr><td>7</td><td>Amendments/Corrections</td>
                            <td class="text-right">0.00</td><td class="text-right">0.00</td><td></td></tr>
                        <tr style="font-weight: bold; background: #e8e4d4;">
                            <td>8</td>
                            <td class="text-right">Output Total</td>
                            <td class="text-right">{{fmt(reportData.stdAEDamountTotal)}}</td>
                            <td class="text-right">{{fmt(reportData.stdVATamountTotal)}}</td>
                            <td></td>
                        </tr>
                    </tbody>
                </table>

                <!-- VAT on Expenses and all other Inputs -->
                <div style="font-weight: bold; margin: 14px 0 6px;">VAT on Expenses and all other Inputs</div>
                <table class="table table-bordered table-condensed" style="font-size: 12px;">
                    <thead>
                        <tr style="background: #4a6e99; color: #fff;">
                            <th style="width: 40px;"></th>
                            <th></th>
                            <th style="width: 160px; text-align: center;">Amount </th>
                            <th style="width: 160px; text-align: center;">Recoverable VAT Amount </th>
                            <th style="width: 140px; text-align: center;">Adjustment </th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr><td>9</td><td>
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedExpensesAED)" ng-click="openVatBreakup('SREXP','Standard Rated Expenses')">Standard Rated Expenses</a>
                            <span ng-if="!hasAmount(reportData.stdRatedExpensesAED)">Standard Rated Expenses</span>
                            </td>
                            <td class="text-right">
                            <a href="" class="vat-link" ng-if="hasAmount(reportData.stdRatedExpensesAED)" ng-click="openVatBreakup('SREXP','Standard Rated Expenses')">{{fmt(reportData.stdRatedExpensesAED)}}</a>
                            <span ng-if="!hasAmount(reportData.stdRatedExpensesAED)">{{fmt(reportData.stdRatedExpensesAED)}}</span>
                            </td>
                            <td class="text-right">{{fmt(reportData.stdRatedExpensesVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>10</td><td>RCM Supplies</td>
                            <td class="text-right">{{fmt(reportData.supplierReverseChargeProAED)}}</td>
                            <td class="text-right">{{fmt(reportData.supplierReverseChargeProVatAmount)}}</td>
                            <td></td></tr>
                        <tr><td>11</td><td>Amendments/Corrections</td>
                           <!--  <td class="text-right">{{fmt(reportData.supplierZreoRateAED)}}</td>
                            <td class="text-right">{{fmt(reportData.supplierZreoRateVatAmount)}}</td> -->
                            <td class="text-right">{{fmt(0)}}</td>
                            <td class="text-right">{{fmt(0)}}</td>
                            <td></td></tr>
                        <tr style="font-weight: bold; background: #e8e4d4;">
                            <td>12</td>
                            <td class="text-right">Input Total</td>
                            <td class="text-right">{{reportData.stdExpensesAEDTotal | number:2}}</td>
                            <td class="text-right">{{reportData.stdExpensesVATTotal | number:2}}</td>
                            <td></td>
                        </tr>
                    </tbody>
                </table>

                <!-- Net VAT Due -->
                <div style="font-weight: bold; margin: 14px 0 6px;">Net VAT Due</div>
                <table class="table table-bordered table-condensed" style="font-size: 12px;">
                    <tbody>
                        <tr>
                            <td style="width:40px;">13</td>
                            <td>Gross VAT Due</td>
                            <td style="width:160px;"></td>
                            <td class="text-right" style="width:160px;">{{reportData.stdVATamountTotal || '0.00'}}</td>
                            <td style="width:140px;"></td>
                        </tr>
                        <tr>
                            <td>14</td>
                            <td>Total Recoverable</td>
                            <td></td>
                            <td class="text-right">{{reportData.stdExpensesVATTotal || '0.00'}}</td>
                            <td></td>
                        </tr>
                        <tr style="font-weight: bold; font-size: 13px; background: #e8e4d4;">
                            <td>15</td>
                            <td class="text-right">Net VAT due</td>
                            <td></td>
                            <td class="text-right">{{reportData.netVatDue || '0.00'}}</td>
                            <td></td>
                        </tr>
                    </tbody>
                </table>

   <div class="text-center" style="margin-top: 14px;">

        <div ng-show="finalizedDocNo"
             style="margin-bottom: 10px; font-weight: bold; color: #2a6496; font-size: 13px;">
            <i class="fa fa-check-circle"></i>
            Finalized Successfully &nbsp;|&nbsp; Doc No: <span>{{finalizedDocNo}}</span>
        </div>

        <button type="button"
                class="btn btn-primary"
                ng-click="finalizeReport()"
                ng-disabled="isFinalized || !reportData">
            <i class="fa fa-check"></i> Finalize
        </button>

    </div>

            </div>

        </div> <!-- /panel-body -->
    </div> <!-- /panel -->
</div> <!-- /wrapper-md -->

<!-- VAT Breakup Modal -->
<script type="text/ng-template" id="vatBreakupModal">
    <div class="modal-header" style="background-color:#2c6496; color:#fff; padding:10px 15px;">
        <h4 class="modal-title" style="margin:0;">
            <i class="fa fa-list"></i> {{vatBreakupTitle}} - Breakup
            <button type="button" class="close" ng-click="closeVatBreakupModal()"
                    style="color:#fff; opacity:1; margin-top:-2px;">
                <span>&times;</span>
            </button>
        </h4>
    </div>

    <div class="modal-body" style="padding:15px; background-color:#f5f5f5;">

        <div class="table-responsive" style="margin-bottom:0;">
            <table class="table table-bordered table-condensed"
                   style="margin-bottom:0; font-size:11px; background:#fff; width:100%;">
                <thead>
                    <tr style="background:#2c6496; color:#fff; font-size:10px; text-align:center;">
                        <th style="min-width:30px;">SI #</th>
                        <th style="min-width:110px;">Transaction No</th>
                        <th style="min-width:90px;">Transaction Date</th>
                        <th style="min-width:160px;">Customer / Payer</th>
                        <th style="min-width:110px;">SST Reg No</th>
                        <th style="min-width:160px;">Narration</th>
                        <th style="min-width:90px;">Voyage</th>
                        <th style="min-width:60px;">Port</th>
                        <th style="min-width:90px;">Amount</th>
                        <th style="min-width:90px;">VAT Amount</th>
                    </tr>
                </thead>
                <tbody>
                    <tr ng-repeat="line in vatBreakupList">
                        <td style="text-align:center; font-size:10px;">{{$index + 1}}</td>
                        <td style="font-size:10px;"><a href="" class="vat-link" ng-click="printVatVoucher(line.transactionNo)" title="Click to print">{{line.transactionNo}}</a></td>
                        <td style="font-size:10px; text-align:center;">{{line.transactionDt}}</td>
                        <td style="font-size:10px;">{{line.customer}}</td>
                        <td style="font-size:10px;">{{line.vatNo}}</td>
                        <td style="font-size:10px;">{{line.narration}}</td>
                        <td style="font-size:10px;">{{line.voyage}}</td>
                        <td style="font-size:10px;">{{line.port}}</td>
                        <td class="text-right" style="font-size:10px;">{{line.amount | number:2}}</td>
                        <td class="text-right" style="font-size:10px;">{{line.tax | number:2}}</td>
                    </tr>
                    <tr ng-if="!vatBreakupList || !vatBreakupList.length">
                        <td colspan="10" class="text-center" style="font-size:11px; padding:10px;">No records found</td>
                    </tr>
                </tbody>
                <tfoot ng-if="vatBreakupList && vatBreakupList.length">
                    <tr style="font-weight:bold; background:#e8e4d4;">
                        <td colspan="8" class="text-right" style="font-size:10px;">Total</td>
                        <td class="text-right" style="font-size:10px;">{{vatBreakupAmountTotal | number:2}}</td>
                        <td class="text-right" style="font-size:10px;">{{vatBreakupTaxTotal | number:2}}</td>
                    </tr>
                </tfoot>
            </table>
        </div>

    </div>

    <div class="modal-footer">
        <button type="button" class="btn btn-default btn-sm" ng-click="closeVatBreakupModal()">Close</button>
    </div>
</script>