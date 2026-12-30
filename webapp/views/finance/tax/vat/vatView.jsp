<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
  <div class="panel panel-default panel-default-form">

    <%@include file="/views/layout/panel-header-form.jsp"%>
    <input type="hidden" value="${form_code}" id="form_code_id">

    <div class="panel-body">


      <!-- Loading Spinner -->
      <div ng-show="isLoading" class="text-center" style="padding: 30px;">
        <i class="fa fa-spinner fa-spin fa-2x" style="color:#4a6e99;"></i>
        <p style="margin-top:8px; color:#666;">Loading VAT Return...</p>
      </div>

      <!-- Error -->
      <div ng-show="errorMsg" class="alert alert-danger" style="margin-top:10px;">
        <i class="fa fa-exclamation-circle"></i> {{errorMsg}}
      </div>

      <!-- Main Content -->
      <div ng-if="hdrData">

        <div class="row" style="margin-bottom:16px;">
          <div class="col-sm-12">
            <div style="background:#4a6e99; color:#fff; padding:8px 14px;
                        border-radius:3px 3px 0 0; font-weight:bold; font-size:13px;">
              VAT Return Details &nbsp;
              <span style="font-size:12px; font-weight:normal;">
                | Doc No: <strong>{{hdrData.docNo}}</strong>
              </span>
            </div>
            <div style="background:#f5f3ec; border:1px solid #ddd; border-top:none;
                        padding:12px 16px; border-radius:0 0 3px 3px;">
              <div class="row">
                <div class="col-sm-3">
                  <label class="control-label" style="font-size:11px; color:#888;">Doc No</label>
                  <p style="font-weight:bold; color:#2a6496;">{{hdrData.docNo}}</p>
                </div>
                <div class="col-sm-3">
                  <label class="control-label" style="font-size:11px; color:#888;">Month / Year</label>
                  <p>{{formatMonthYear(hdrData.monthYear)}}</p>
                </div>
                <div class="col-sm-3">
                  <label class="control-label" style="font-size:11px; color:#888;">Output VAT</label>
                  <p style="color:#2a6496; font-weight:bold;">{{hdrData.outputVat | number:2}}</p>
                </div>
                <div class="col-sm-3">
                  <label class="control-label" style="font-size:11px; color:#888;">Input VAT</label>
                  <p style="color:#2a6496; font-weight:bold;">{{hdrData.inputVat | number:2}}</p>
                </div>
              </div>
              <div class="row" style="margin-top:10px;">
                <div class="col-sm-3">
                  <label class="control-label" style="font-size:11px; color:#888;">Net Payable</label>
                  <p style="color:#c0392b; font-weight:bold; font-size:14px;">{{hdrData.netPayable | number:2}}</p>
                </div>
                <div class="col-sm-3">
                  <label class="control-label" style="font-size:11px; color:#888;">Payment Voucher</label>
                  <p>{{hdrData.paymentVoucher || '-'}}</p>
                </div>
              </div>
            </div>
          </div>
        </div>

        <div style="font-weight:bold; font-size:12px; margin-bottom:5px;">VAT on Sales and all other Outputs</div>
        <table class="table table-bordered table-condensed" style="font-size:12px; margin-bottom:16px;">
          <thead>
            <tr style="background:#4a6e99; color:#fff;">
              <th style="width:40px;"></th>
              <th>Description</th>
              <th style="width:160px; text-align:center;">Amount</th>
              <th style="width:160px; text-align:center;">VAT Amount</th>
              <th style="width:140px; text-align:center;">Adjustment</th>
            </tr>
          </thead>
          <tbody>
            <tr ng-repeat="row in outputRows"
                ng-style="row.rowRef == '8' && {'background':'#e8e4d4', 'font-weight':'bold'}">
              <td style="text-align:center; color:#555;">{{row.rowRef}}</td>
              <td ng-style="row.rowRef == '8' && {'text-align':'right', 'padding-right':'10px'}">{{row.description}}</td>
              <td class="text-right">{{row.amountAed | number:2}}</td>
              <td class="text-right">{{row.vatAmount | number:2}}</td>
              <td class="text-right">{{row.adjustment | number:2}}</td>
            </tr>
          </tbody>
        </table>

        <div style="font-weight:bold; font-size:12px; margin-bottom:5px;">VAT on Expenses and all other Inputs</div>
        <table class="table table-bordered table-condensed" style="font-size:12px; margin-bottom:16px;">
          <thead>
            <tr style="background:#4a6e99; color:#fff;">
              <th style="width:40px;"></th>
              <th>Description</th>
              <th style="width:160px; text-align:center;">Amount</th>
              <th style="width:160px; text-align:center;">Recoverable VAT Amount</th>
              <th style="width:140px; text-align:center;">Adjustment</th>
            </tr>
          </thead>
          <tbody>
            <tr ng-repeat="row in inputRows"
                ng-style="row.rowRef == '12' && {'background':'#e8e4d4', 'font-weight':'bold'}">
              <td style="text-align:center; color:#555;">{{row.rowRef}}</td>
              <td ng-style="row.rowRef == '12' && {'text-align':'right', 'padding-right':'10px'}">{{row.description}}</td>
              <td class="text-right">{{row.amountAed | number:2}}</td>
              <td class="text-right">{{row.vatAmount | number:2}}</td>
              <td class="text-right">{{row.adjustment | number:2}}</td>
            </tr>
          </tbody>
        </table>

        <div style="font-weight:bold; font-size:12px; margin-bottom:5px;">Net VAT Due</div>
        <table class="table table-bordered table-condensed" style="font-size:12px; margin-bottom:20px;">
          <tbody>
            <tr ng-repeat="row in netRows"
                ng-style="row.rowRef == '15' && {'font-weight':'bold', 'font-size':'13px', 'background':'#e8e4d4'}">
              <td style="width:40px; text-align:center; color:#555;">{{row.rowRef}}</td>
              <td ng-style="row.rowRef == '15' && {'text-align':'right', 'padding-right':'10px'}">{{row.description}}</td>
              <td style="width:160px;" class="text-right"></td>
              <td style="width:160px;" class="text-right">{{row.vatAmount | number:2}}</td>
              <td style="width:140px;"></td>
            </tr>
          </tbody>
        </table>

        <div class="row" style="margin-top:6px;">

          <div class="col-sm-6">
            <div style="background:#f5f3ec; border:1px solid #ddd; border-radius:3px; padding:10px 16px;">
              <div class="row">
                <div class="col-sm-6">
                  <label class="control-label" style="font-size:11px; color:#888; display:block; margin-bottom:3px;">Finalized By</label>
                  <span style="font-weight:bold; color:#333; font-size:12px;">{{hdrData.finalizedBy}}</span>
                </div>
                <div class="col-sm-6">
                  <label class="control-label" style="font-size:11px; color:#888; display:block; margin-bottom:3px;">Finalized On</label>
                  <span style="font-weight:bold; color:#333; font-size:12px;">{{hdrData.finalizedOn | date:'dd-MM-yyyy HH:mm'}}</span>
                </div>
              </div>
            </div>
          </div>

          <div class="col-sm-6" style="padding-top:10px;">
            <button type="button" ng-if="hdrData.paymentVoucher==''"
                    class="btn btn-success"
                    ng-click="openPayment()"
                    style="padding:7px 20px; margin-right:6px;">
              <i class="fa fa-money"></i> Payment
            </button>
            <button type="button"
                    class="btn btn-info"
                    ng-click="openReceipt()" ng-if="hdrData.paymentVoucher==''"
                    style="padding:7px 20px; margin-right:6px;">
              <i class="fa fa-file-text-o"></i> Receipt
            </button>
            <button type="button"
                    class="btn btn-default"
                    ng-click="goBack()"
                    style="padding:7px 20px;">
              <i class="fa fa-arrow-left"></i> Back
            </button>
          </div>

        </div>

      </div>

    </div>
  </div>
</div>
