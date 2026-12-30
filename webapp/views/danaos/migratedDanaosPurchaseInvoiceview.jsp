<div class="wrapper-md">
 <div class="panel panel-default panel-default-form" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
			<form class="form-horizontal" name="migratedDanaosPurchaseInvoiceViewForm" role="form">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Invoice No.
								</label>
								<div class="col-md-5">
        							 {{danaosPinCollection.invoiceNo}}
        						</div>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6 ">
							<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Inv.Date
								</label>
								<div class="col-md-5">
        							 {{danaosPinCollection.datePin}}
        						</div>
								</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
							<label class="col-md-3 control-label padding-top-0 bold" > Supplier.
								</label>
								<div class="col-md-5">
        							 {{danaosPinCollection.supplier}}
        						</div>
							</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Party Inv.No.
								</label>
								<div class="col-md-5">
        							 {{danaosPinCollection.partyInvoiceNo}}
        						</div>
								</div>
								<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Purchase No.
								</label>
								<div class="col-md-5">
        							 {{danaosPinCollection.purchaseNo}}
        						</div>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
										<label class="col-md-3 control-label padding-top-0 bold">  Party Inv.Dt.
										</label>
										<div class="col-md-5">
		        							 {{danaosPinCollection.partyInvoiceDt}}
		        						</div>
									</div>
									<div class="form-group">
										<label class="col-md-3 control-label padding-top-0 bold">  Due Date
										</label>
										<div class="col-md-5">
		        							 {{danaosPinCollection.dueDate}}
		        						</div>
									</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="col-sm-3 col-md-3 col-lg-3">
								<div class="form-group">
								<label class="col-md-6 control-label padding-top-0 bold"> Currency
									</label>
									<div class="col-md-5">
	        							 {{danaosPinCollection.currency}}
	        						</div>
								</div>
							</div>
							<div class="col-sm-3 col-md-3 col-lg-3">
								<div class="form-group">
								<label class="col-md-6 control-label padding-top-0 bold"> Exchange Rate
									</label>
									<div class="col-md-5">
	        							 {{danaosPinCollection.exchangeRate}}
	        						</div>
								</div>
							</div>
							<div class="col-sm-3 col-md-3 col-lg-3">
								<div class="form-group">
								<label class="col-md-3 control-label padding-top-0 bold"> Amount
									</label>
									<div class="col-md-5">
	        							 {{danaosPinCollection.amount | number:3}}
	        						</div>
								</div>
							</div>
							<div class="col-sm-3 col-md-3 col-lg-3">
								<div class="form-group">
								<label class="col-md-5 control-label padding-top-0 bold"> Amount(USD)
									</label>
									<div class="col-md-6">
	        							 {{danaosPinCollection.amountUSD | number:3}}
	        						</div>
								</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="col-sm-6 col-md-6 col-lg-6">
							<div class="form-group">
							<label class="col-md-3 control-label padding-top-0 bold"> Company
							</label>
							<div class="col-md-5">
        							 {{danaosPinCollection.company}}
        						</div>
							</div>
							<div class="form-group">
							<label class="col-md-3 control-label padding-top-0 bold"> Description
								</label>
								<div class="col-md-5">
        							 {{danaosPinCollection.description}}
        						</div>
							</div>
							</div>
						</div>
					</div>
			</form>
	
     <div class="table-responsive " style="border:0px solid red">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border:0px solid Red" style="border:0px solid red">
     <thead class="dataTables-Main-Head">
      <tr>
        <th>Sub Grp.Code / Name</th>
        <th>Account Code / Name</th>
        <th>Short Details</th>
        <th>Cur</th>
        <th>Amount</th>
        <th>Amount(USD)</th>
        <th>Rate</th>
        <th>Vessel</th>
        <th>Voyage</th>
        <th>Service</th>
     </thead>
      <tbody>
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection" class="lpo_cls">
              <td class="sorting width_15">{{objItem.subGrpCode}}/{{objItem.subGrpName}}</td>
              <td class="sorting width_28">{{objItem.accCode}}/{{objItem.accName}}</td>
              <td class="sorting width_13">{{objItem.shtDet}}</td>
              <td class="sorting width_15">{{objItem.currency}}</td>
              <td class="sorting width_13 text-right">{{objItem.amt | number:2}}</td>
              <td class="sorting width_13 text-right">{{objItem.amtUSD | number:2}}</td>
              <td class="sorting width_13 text-right">{{objItem.rate}}</td>
              <td class="sorting width_13">{{objItem.vessel}}</td>
              <td class="sorting width_13">{{objItem.voyage}}</td>
              <td class="sorting width_13">{{objItem.service}}</td>
            </tr>
      		 <tr>
               <td colspan="4" align="right" class="bold">Total</td>
               <td class="sorting width_13 bold text-right">{{danaosPinCollection.totalAmt | number:3}}</td>
               <td class="bold text-right">{{danaosPinCollection.totalAmtUSD | number:3}}</td>
                <td colspan="3"></td>
            </tr>
       </tbody>
    </table>
    </div>
    
    <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
            <div class="content">
              <div class="form-actions">
           <div class="row">
            <div class="col-md-12">   
             <button class="btn btn-success"
             ng-click="printPurchaseInvoice(danaosPinCollection.invoiceNo)">
              <i class="fa fa-save"></i> Print
             </button>          
             <button class="btn btn-danger" type="reset"
              class="btn btn-success" ng-click="cancel()">
              <i class="fa fa-close"></i> Cancel
             </button>
            </div>
           </div>
          </div><!-- /form-actions -->
         </div>
        </div>
       </div>
    </div>
</div>
</div>