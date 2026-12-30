 <style>
 .ngdialog-overlay{
 
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	    max-width: 100%;
    width: 85%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
</style>
<div class="wrapper-md">
	
<div class="panel-body float-left padding-0" st-table="displayedCollection2" st-safe-src="rowCollectionsplit">
   <div class="row padding-top-10">
   <div class="col-sm-12">
		   <div class="table-responsive" >
		  
		    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
		     <thead class="dataTables-Main-Head">     	
		      <tr role="row">
		     <!--   <th class="width_1"></th> -->
		       
               <th class="sorting width_9" st-sort="transno">Voucher No</th>
		       <th class="sorting width_9" st-sort="chequedt">Voucher Date</th>
		       <th class="sorting width_9" st-sort="chequedt">Ex-Rate</th>
		       <th class="sorting width_9" st-sort="chequedt">TC Amount</th>
		       <th class="sorting width_9" st-sort="bookdr">BC Amount</th>
		     
		      </tr>
		     </thead>
		     <tbody class="dataTables-Main-Body">
		     
		     		         
 
 


		     
		      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, row) in displayedCollection2">
		      <!--  <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="objTranslationItem.select" id="select{{trIndex}}" ng-change="calculateTotalAmountForIA(displayedCollection)"><i></i></label></td> -->
		       <td>
		         <span tooltip="{{row.invoiceNo}}" class="tool-tip-span" ng-bind="row.voucherNo" data-ng-click="showInvoicePopup(row)" "></span>
		       </td>
		        <td class="tool-tip-span text-right">
		        <span tooltip="{{row.invoiceAmount}}" ng-bind="row.voucherDate"></span>
		       </td>
		       <td>
		        <span tooltip="{{row.currencyCode}}" class="tool-tip-span" ng-bind="row.exRate"></span>
		       </td>
		       <td class="tool-tip-span text-right">
		        <span tooltip="{{row.exchangeRate}}" ng-bind="row.tcAmount"></span>
		       </td>
		       <td class="tool-tip-span text-right" >
		        <span tooltip="{{row.receivedAmount}}"  ng-bind="row.bcAmount"></span>
		       </td>
		      </tr>
		     </tbody>
		    </table>
		</div>
	</div>
	<div align="center">
		<div class="row">
		<button class="btn btn-primary" type="button" id="export"
									ng-click="excel()">
									<i class="fa fa-download"></i> Export
								</button></div></div>
<!-- 		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<div class="form-group pull-right">
					
					<label class="col-md-3 control-label"> Total TC Amt</label>
					<div class="col-md-3">
						<input type="text" class="form-control input-sm text-right"
							ng-model="totalTCAmount" readonly
							name="TC Total">
					</div>
					
					<label class="col-md-3 control-label"> Total BC Amt</label>
					<div class="col-md-3">
						<input type="text" class="form-control input-sm text-right"
							ng-model="totalBCAmount" readonly
							name="BC Total">
					</div>
					
				</div>
			</div>
		</div> -->
		
	<!--  <div align="center">
		<div class="row">
			<div class="col-md-12">
				<div class="form-group ">
					<button class="btn btn-success" ng-click="saveInvoiceDtl(displayedCollection)" type="button">Submit</button>
					<button class="btn btn-danger" ng-click="cancelng()" type="button">Cancel</button>
				</div>
				
  			</div>
  		</div>
	</div>
	
	 -->
	
  </div>
  <footer class="panel-footer">
   </footer>
</div>
</div>
