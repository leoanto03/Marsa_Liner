<div class="panel panel-default">


  <div class="panel-body">
    <div class="row">

      <!-- Invoice Date -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Invoice Date <span class="text-danger">*</span></label>
          <input type="text" class="form-control" ng-model="header.invoiceDate" readonly />
        </div>
      </div>

      <!-- Company -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Company <span class="text-danger">*</span></label>
          <input type="text" class="form-control" ng-model="header.company" readonly />
        </div>
      </div>

      <!-- Linked Invoice No (PO) -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Purchase Order No</label>
          <input type="text" class="form-control" ng-model="header.linkedInvoiceNo" readonly />
        </div>
      </div>

      <!-- Supplier -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Supplier</label>
          <input type="text" class="form-control" ng-model="header.marsaVendorName" readonly />
        </div>
      </div>

    </div>

    <div class="row">

      <!-- Supplier Invoice No -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Supplier Invoice No <span class="text-danger">*</span></label>
          <input type="text" class="form-control" ng-model="header.supplierInvoiceNo" readonly />
        </div>
      </div>

      <!-- Supplier Invoice Date -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Supplier Invoice Date <span class="text-danger">*</span></label>
          <input type="text" class="form-control" ng-model="header.supplierInvoiceDate" readonly />
        </div>
      </div>

      <!-- Currency -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Currency <span class="text-danger">*</span></label>
          <input type="text" class="form-control" ng-model="header.currency" readonly />
        </div>
      </div>

      <!-- Exchange Rate -->
      <div class="col-md-3">
        <div class="form-group">
          <label>Exchange Rate</label>
          <input type="text" class="form-control" ng-model="header.exchangeRate" readonly />
        </div>
      </div>

    </div>

    <div class="row">

      <!-- TC Amount -->
      <div class="col-md-3">
        <div class="form-group">
          <label>TC Amount ({{ header.currency }})</label>
          <input type="text" class="form-control" ng-model="header.totalTc" readonly />
        </div>
      </div>

      <!-- BC Amount -->
      <div class="col-md-3">
        <div class="form-group">
          <label>BC Amount ({{ header.currency }})</label>
          <input type="text" class="form-control" ng-model="header.totalBc" readonly />
        </div>
      </div>

    </div>
  </div>
</div>


<!-- ===== DETAIL GRID SECTION ===== -->
<div class="panel panel-default">
  <div class="panel-body">
    <div class="table-responsive">
      <table class="table table-bordered table-hover">
        <thead style="background-color: #1a3c5e; color: white;">
          <tr>
            <th></th>
            <th>Purchase Order No</th>
            <th>Item</th>
            <th>Product Description</th>
            <th>PO Qty</th>
            <th>Rec Qty</th>
            <th>Inv Qty</th>
            <th>Unit Price</th>
            <th>Total Price</th>
            <th>Dis %</th>
            <th>Dis Amt ({{ header.currency }})</th>
            <th>Tax %</th>
            <th>Tax Amt ({{ header.currency }})</th>
            <th>Total Amt ({{ header.currency }})</th>
            <th>Department</th>
            <th>Budget</th>
          </tr>
        </thead>
        <tbody>
          <tr ng-repeat="row in details">
            <td><input type="checkbox" /></td>
            <td>{{ row.purchaseOrderNo }}</td>
            <td>{{ row.item }}</td>
            <td>{{ row.description }}</td>
            <td>{{ row.poQty }}</td>
            <td>{{ row.recQty }}</td>
            <td>{{ row.invoiceQty }}</td>
            <td>{{ row.unitPrice }}</td>
            <td>{{ row.totalPrice }}</td>
            <td>{{ row.disPer }}</td>
            <td>{{ row.discountAmount }}</td>
            <td>{{ row.taxPer }}</td>
            <td>{{ row.taxAmount }}</td>
            <td>{{ row.totalAmt }}</td>
            <td>{{ row.department }}</td>
            <td>{{ row.budget }}</td>
          </tr>
        </tbody>
        <tfoot>
          <tr>
            <td colspan="8" class="text-right"><strong>Total Amount:</strong></td>
            <td>{{ totals.totalAmount }}</td>
            <td></td>
            <td></td>
            <td></td>
            <td></td>
            <td>{{ totals.totalAmount }}</td>
            <td colspan="2"></td>
          </tr>
        </tfoot>
      </table>
    </div>

    <!-- Bottom Totals -->
    <div class="row">
      <div class="col-md-4 col-md-offset-8">
        <table class="table table-condensed">
          <tr>
            <td><strong>Total Amount ({{ header.currency }})</strong></td>
            <td class="text-right"><strong>{{ totals.totalAmount }}</strong></td>
          </tr>
          <tr>
            <td><strong>Total Advance Amount ({{ header.currency }})</strong></td>
            <td class="text-right"><strong>{{ totals.totalAdvance }}</strong></td>
          </tr>
          <tr>
            <td><strong>Net Amount ({{ header.currency }})</strong></td>
            <td class="text-right"><strong>{{ totals.netAmount }}</strong></td>
          </tr>
        </table>
      </div>
    </div>
    <!-- Bottom Center Back Button -->
<div class="row" style="margin-top: 20px; margin-bottom: 20px;">
    <div class="col-md-12 text-center">
        <button class="btn btn-danger" ng-click="goBack()">
            <i class="fa fa-arrow-left"></i> Back
        </button>
    </div>
</div>

  </div>
</div>