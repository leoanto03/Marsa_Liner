<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">Set off</div>
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-4 col-lg-4 ">
				<fieldset>
						<div class="form-group">
							<label class="col-md-4 control-label  bold">Setoff No</label>
							<div class="col-md-8">
								<label class="col-md-7 control-label  vessel-text" >{{pendingSupplierInvoices.setOffNo}}</label>
								
								<label class=" control-label"></label>
							</div>
						</div>
						
						<div class="form-group" ng-if="paytopaydisputedflag">
										<label class="control-label col-md-5 ">Payer to Payer with Dispute Revenue</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="paytopaydisputedflag" ng-disabled="paytopaydisputedflag">
											<i></i>
										</div>
									</div>
									
											<div class="form-group" ng-if="paytopayfreightflag">
										<label class="control-label col-md-5 ">Payer to Payer with Freight Received</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="paytopayfreightflag" ng-disabled="paytopayfreightflag">
											<i></i>
										</div>
									</div>
									
										<div class="form-group" ng-if="!paytopaydisputedflag && !paytopayfreightflag && payerNameFil!=null">
										<label class="control-label col-md-5 ">Payer to Payer</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="paytopayflag" checked="true" ng-disabled="true">
											<i></i>
										</div>
									</div>
									
										<div class="form-group" ng-if="!paytopaydisputedflag && !paytopayfreightflag && payerNameFil==null">
										<label class="control-label col-md-5 ">Payer to Supplier</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="paytosupflag" checked="true" ng-disabled="true">
											<i></i>
										</div>
									</div>
					</fieldset>
						</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group" ng-if="payerNameFil==null">
							<label class="col-md-4 control-label  bold">Payer</label>
							<div class="col-md-8">
								<label class="col-md-7 control-label  vessel-text" ng-bind="payerName"></label>
							</div>
						</div>
						
							<div class="form-group" ng-if="payerNameFil!=null">
							<label class="col-md-4 control-label  bold">Payer</label>
							<div class="col-md-8">
								<label class="col-md-7 control-label  vessel-text" ng-bind="payerName"></label>
							</div>
						</div>
						
						
									
					</fieldset>
				</div>
				
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group" ng-if="payerNameFil==null">
							<label class="col-md-4 control-label  bold">Supplier</label>
							<div class="col-md-8">
								<label class="col-md-7 control-label  vessel-text" ng-bind="supplierName"></label>
							</div>
						</div>
						
							<div class="form-group" ng-if="payerNameFil!=null">
							<label class="col-md-4 control-label  bold">Payer</label>
							<div class="col-md-8">
								<label class="col-md-7 control-label  vessel-text" ng-bind="payerNameFil"></label>
							</div>
						</div>
						
					
					</fieldset>
				</div>
			</div>
		</div>
		
			
	<div class="">
						<div class="" ng-repeat="(tIndex, filelist) in viewInvoiceHeader.files">
								<a id="tbnewExport{{tIndex}}" style="display: block"
											href="quotationfilePath/{{pendingSupplierInvoices.setOffNo}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green"> {{filelist.filename}}</a>
											 
										<!-- 	<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button> -->
							</div> 
						 
					</div>
	</div>

<div class="row">
	<div class="panel-body float-left padding-0">
	  <div class="col-md-6" ng-if="payerNameFil==null || payerNameFil!=null">
	   <div class="table-responsive" >
	   <table class="table table-striped table-bordered table-hover dataTable no-footer">
	   	<thead class="dataTables-Main-Head">
	   		<tr role="row">
	     	  <th >Payer Invoices</th>
	     	</tr>
	   	</thead>
	   </table>
	    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
	     <thead class="dataTables-Main-Head">     	
	      <tr role="row">
	      
	       <th class="sorting width_8 padding-both-side-2" >Inv No</th>
	       <th class="sorting width_8 padding-both-side-2" >Inv Amt</th>
	       <th class="sorting width_12 padding-both-side-2" >TC Amt</th>
	       <th class="sorting width_12 padding-both-side-2" >BC Amt</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, objpendingPayerInvoice) in pendingPayerInvoices">
	       <td>
	         <span tooltip="{{objpendingPayerInvoice.invoiceNo}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.invoiceNo"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.invoiceAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.invoiceAmount"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.tcAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.tcAmount"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.bcAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.bcAmount"></span>
	       </td>
	      </tr>
	     </tbody>
	    </table>
	   </div>
	  
	  
	  <br>
	  <!-- <div class="form-group hidden-group">
		<label class="col-md-5 control-label">Disputed revenue(Payer)</label>
		<div class="col-md-6">
			<input type="text" data-ng-model="payerDisputedRevenue"
			class="form-control input-sm ng-pristine ng-valid ng-touched" readonly></input>
		</div>
		</div> -->
	  	
	  </div>
	  
	  
	  
	  	  <div class="col-md-6" ng-if="payerNameFil!=null">
	   <div class="table-responsive" >
	   <table class="table table-striped table-bordered table-hover dataTable no-footer">
	   	<thead class="dataTables-Main-Head">
	   		<tr role="row">
	     	  <th >Payer Invoices</th>
	     	</tr>
	   	</thead>
	   </table>
	    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
	     <thead class="dataTables-Main-Head">     	
	      <tr role="row">
	      
	       <th class="sorting width_8 padding-both-side-2" >Inv No</th>
	       <th class="sorting width_8 padding-both-side-2" >Inv Amt</th>
	       <th class="sorting width_12 padding-both-side-2" >TC Amt</th>
	       <th class="sorting width_12 padding-both-side-2" >BC Amt</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, objpendingPayerInvoice) in pendingPayerInvoicesfil">
	       <td>
	         <span tooltip="{{objpendingPayerInvoice.invoiceNo}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.invoiceNo"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.invoiceAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.invoiceAmount"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.tcAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.tcAmount"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.bcAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.bcAmount"></span>
	       </td>
	      </tr>
	     </tbody>
	    </table>
	   </div>
	  
	  
	  <br>
<!-- 	  <div class="form-group hidden-group">
		<label class="col-md-5 control-label">{{accountCode}}</label>
		<div class="col-md-6">
			<input type="text" data-ng-model="payerDisputedRevenue"
			class="form-control input-sm ng-pristine ng-valid ng-touched" readonly></input>
		</div>
		</div> -->
	  	
	  </div>
	  
	  
	  
	  
	  
	  
	  
	  
	  <div class="col-md-6" ng-if="payerNameFil==null">
	   <div class="table-responsive" >
	   <table class="table table-striped table-bordered table-hover dataTable no-footer">
	   	<thead class="dataTables-Main-Head">
	   		<tr role="row">
	     	  <th >Supplier Invoices</th>
	     	</tr>
	   	</thead>
	   </table>
	    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
	     <thead class="dataTables-Main-Head">     	
	      <tr role="row">
	      
	       <th class="sorting width_8 padding-both-side-2" >Inv No</th>
	       <th class="sorting width_12 padding-both-side-2" >TC Amt</th>
	       <th class="sorting width_12 padding-both-side-2" >BC Amt</th>
	      </tr>
	     </thead>
	     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, objpendingPayerInvoice) in pendingSupplierInvoices">
	       <td>
	         <span tooltip="{{objpendingPayerInvoice.invoiceNo}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.invoiceNo"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.tcAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.tcAmount"></span>
	       </td>
	       <td>
	        <span tooltip="{{objpendingPayerInvoice.bcAmount}}" class="tool-tip-span" ng-bind="objpendingPayerInvoice.bcAmount"></span>
	       </td>
	      </tr>
	     </tbody>
	    </table>
	   </div>
	  
	  	 <br>
	  <div class="form-group hidden-group">
		<label class="col-md-5 control-label">{{accountCode}}</label>
		<div class="col-md-6" ng-if="supplierDisputedRevenue !=0">
			<input type="text" data-ng-model="supplierDisputedRevenue"
			class="form-control input-sm ng-pristine ng-valid ng-touched" readonly></input>
		</div>
	</div>
	  </div>
	  
		
	  </div>
  </div>
 
	 <br>
    <div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<div class="form-group" ng-if="payerNameFil==null || payerNameFil!=null">
				
				<label class="col-md-3 control-label"> Payer's Total</label>
				<div class="col-md-3">
					<input type="text" class="form-control input-sm"
						ng-model="totalPayerBCAmount" readonly
						name="BC Total">
				</div>
				
				<div class="form-group" ng-if="payerNameFil!=null">
				<label class="col-md-3 control-label"> Payer's Total</label>
				<div class="col-md-3">
					<input type="text" class="form-control input-sm"
						ng-model="totalPayerfilBCAmount" readonly
						name="BC Total">
				</div>
				</div>
				<div class="form-group" ng-if="payerNameFil==null">
				<label class="col-md-3 control-label"> Supplier's Total</label>
				<div class="col-md-3">
					<input type="text" class="form-control input-sm"
						ng-model="totalSupplierBCAmount" readonly
						name="BC Total">
				</div>
				</div>
			</div>
		</div>
	</div>

	
   <div class="form-actions">
			<div class="row">
				<div class="col-md-12">
   				    <button class="btn btn-success" ng-click="printSetOff(pendingSupplierInvoices.setOffNo)" type="button">Print</button>
   					<button class="btn btn-danger" ng-click="cancel()" type="button">Back to List</button>
   				</div>
   			</div>
   	</div>
  </div>
