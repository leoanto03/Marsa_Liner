<style>
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 
 { 
  background-color:white !important; 
  border:0px !important; 
 }

</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
   <%@include file="/views/layout/panel-header-form.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id" />
  <div class="panel-body">
   <form name="surveyInvoiceForm" class="form-horizontal" novalidate>
    <div class="row book-widget-row">
		<div class="col-sm-12 col-md-4 col-lg-4">
			<fieldset>
	
				<div class="form-group">
					<label class="col-md-5 control-label"> Company<span style="color: red;"> *</span>
					</label>
					<div class="col-md-7">
			        	 
			        	 <selectivity ng-if="!edit && isApprove" list="companyList" ng-model="surveyInvoiceData.company" property="surveyInvoiceData.company"
						id="company_id" object="company" name="company_id" validation="required" friendly-name="Company" form-name="surveyInvoiceForm"></selectivity>
					</div>					
				</div>
	     		<div class="form-group">
					<label class="col-md-5 control-label"> Party Invoice No<span style="color: red;"> *</span>
					</label>
					<div class="col-md-7">
						<input type="text" class="form-control input-sm" ng-model="surveyInvoiceData.partyInvoiceNo"
						name="Party Invoice No" validation="required" friendly-name="Party Invoice No" >
					</div>
				</div>
				<div class="form-group">
			        <label class="col-md-5 control-label">Bunker Confirm No<span style="color: red;"> *</span></label>
			        <div class="col-md-7">
			        	 <selectivity list="arrangedBunkerConfirmList" property="surveyInvoiceData.bunkerConfNo" ng-model="surveyInvoiceData.bunkerConfNo" id="txtBunkerConf"
			        	 name="Bunker Confirm No" validation="required" friendly-name="Bunker Confirm No" form-name="surveyInvoiceForm" ng-if="!edit && !isApprove"></selectivity>
			        	 <input type="text" class="form-control" id="txtBunkerConf" name="Bunker Confirm No " ng-model="surveyInvoiceData.bunkerConfNo" ng-if="edit && !isApprove" 
			        	 ng-disabled="true" />
			        	 <input type="text" class="form-control" id="txtBunkerConf" name="Bunker Confirm No " ng-model="surveyInvoiceData.bunkerConfNo" ng-if="!edit && isApprove" 
			        	 ng-disabled="true" />
			        </div>
		       	</div>	
		       	<!-- <div class="form-group">
			        <label class="col-md-5 control-label">Surveyor</label>
			        <div class="col-md-7">
			         	 <selectivity list="surveyorList" property="surveyInvoiceData.surveyor" id="txtSurveyor"></selectivity>
			         	 <input type="hidden" class="form-control" id="txtSurveyor" name="Surveyor" ng-model="surveyInvoiceData.surveyor" ng-disabled="true" />
			         	 <input type="hidden" class="form-control" id="txtSurveyorCode" name="Surveyor Code" ng-model="surveyInvoiceData.surveyorCode" ng-disabled="true" />
				        <input type="text" class="form-control" id="txtSurveyorName" name="Port" ng-model="surveyInvoiceData.surveyorName" ng-disabled="true" />
			        </div>
		       	</div>	 -->
				<div class="form-group">
					<label class="col-md-5 control-label"> Currency
						<span style="color: red;">*</span>
					</label>
					<div class="col-md-7">
						<selectivity list="currencyList" property="surveyInvoiceData.currency" name="Currency"  
						id="currency" object="currency" validation="required" friendly-name="Currency" form-name = "surveyInvoiceForm"
						ng-model="surveyInvoiceData.currency"></selectivity>
					</div>
				</div>  
				<div class="form-group">
						<label class="col-md-5 control-label"> Exchange Rate
							<span style="color: red;">*</span>
						</label>
						<div class="col-md-7">
							<input type="text" class="form-control input-sm"  ng-model="surveyInvoiceData.exchangeRate"
								name="Exchange Rate" validation="required" friendly-name="Exchange Rate">
						</div>
				</div>
				  
			</fieldset>
		</div>
	    	<div class="col-sm-12 col-md-4 col-lg-4">
			<fieldset>
				<div class="form-group">
						<label for="inputPassword" class="control-label col-md-5">Invoice Date
						<span style="color: red;">*</span></label>
						<div class="col-md-7">
							<div class="input-group input-append date" id="pi_date">
								<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
								ng-model="surveyInvoiceData.surveyorInvoiceDate" name="Date" id="purchase_invoice_date"
								validation="required" friendly-name="Invoice Date" />
							 	<span class="input-group-addon add-on">
       								<span class="glyphicon glyphicon-calendar"></span>
   								 </span>
		     				</div>
						</div>
				</div>
				
	
				<div class="form-group">
					<label for="inputPassword" class="control-label col-md-5">Party Invoice Date
					<span style="color: red;">*</span></label>
					<div class="col-md-7">
						<div class="input-group input-append date" id="party_date">
							<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
							 ng-model="surveyInvoiceData.partyInvoiceDate" name="Party Invoice Date" id="party_invoice_date"
							 validation="required" friendly-name="Party Invoice Date">
							 <span class="input-group-addon add-on">
      								<span class="glyphicon glyphicon-calendar"></span>
  								 </span>
       				     </div>
					</div>
				</div>
				<div class="form-group ">
			        <label class="col-md-5 control-label">Vessel</label>
			        <div class="col-md-7">
				        <!-- <selectivity list="vesselList" property="surveyInvoiceData.vesselCode" id="txtVesselCode"></selectivity> -->
				        <input type="hidden" class="form-control" id="txtVesselCode" name="Vessel " ng-model="surveyInvoiceData.vesselCode" ng-disabled="true" />
				        <input type="text" class="form-control" id="txtVesselName" name="Vessel " ng-model="surveyInvoiceData.vesselName" ng-disabled="true" /> 			        
			        </div>
		       	</div>	 
		        <div class="form-group ">
			        <label class="col-md-5 control-label">Port</label>
			        <div class="col-md-7">
				       <!-- <selectivity list="portList" property="surveyInvoiceData.portCode" id="txtPortCode"></selectivity> -->	        
				       <input type="hidden" class="form-control" id="txtPortCode" name="Port" ng-model="surveyInvoiceData.portCode" ng-disabled="true" />
				        <input type="text" class="form-control" id="txtPortName" name="Port" ng-model="surveyInvoiceData.portCode" ng-disabled="true" />
			        </div>
		       	</div>
				<div class="form-group">
					<label class="col-md-5 control-label"> TC Amount
						<span style="color: red;">*</span>
					</label>
					<div class="col-md-7">
						<input type="text" class="form-control input-sm" ng-model="surveyInvoiceData.tcAmount"
							name="Amount(USD)" ng-keyup="amountLocalCalculation(surveyInvoiceData.tcAmount)"
							validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="Amount(USD)" >
					</div>
				</div>
	     	</fieldset>
		</div>
		    <div class="col-sm-12 col-md-4 col-lg-4">
				<!-- <div class="form-group">
					<label class="col-md-5 control-label"> Supplier
						<span style="color: red;">*</span>
					</label>
					<div class="col-md-7">
							
						<selectivity list="supplierList" property="surveyInvoiceData.supplier" ng-model="surveyInvoiceData.supplier"  id="supplier_id" name="supplier_id"
						object="supplier" validation="required" friendly-name="supplier" form-name = "surveyInvoiceForm"></selectivity>
					</div>
				</div> -->
		    	<div class="form-group">
	       			<label for="inputPassword" class="control-label col-md-5">Due Date</label>
					<div class="col-md-7">
						<div class="input-group input-append date" id="du_date">
							<input type="text" class="form-control input-sm" name="Due Date"
							placeholder="dd/mm/yyyy" id="due_date"
							ng-model="surveyInvoiceData.dueDate" validation="required" friendly-name="Due Date" >
							<span class="input-group-addon add-on">
      							<span class="glyphicon glyphicon-calendar"></span>
  							</span>
	      				 </div>
					</div>
	     		</div>
	     		 <div class="form-group">
					<label class="col-md-5 control-label"> Purchase Order No
					</label>
					<div class="col-md-7">						
						<input type="text" class="form-control input-sm" name="Purchase Order No"
							 id="purchaseOrder_id"
							ng-model="surveyInvoiceData.purchaseOrderNo" ng-disabled="true" />
					</div>
				</div>
	     		<div class="form-group">
			        <label class="col-md-5 control-label">Supplier</label>
			        <div class="col-md-7">
			        	 <!-- <selectivity list="supplierList" property="surveyInvoiceData.supplierCode" id="txtSupplierCode"></selectivity> -->
			        	 <input type="hidden" class="form-control" id="txtSupplierCode" name="Supplier " ng-model="surveyInvoiceData.supplierCode" ng-disabled="true" />
			        	 <input type="text" class="form-control" id="txtSupplierName" name="Supplier " ng-model="surveyInvoiceData.supplierName" ng-disabled="true" />
			        </div>
		       	</div>
		     	 <div class="form-group">
					<label for="inputPassword" class="control-label col-md-5">Description</label>
					<div class="col-md-7">
							<textarea rows="1" cols="3" class="form-control resize-vertical" name="Description" ng-model="surveyInvoiceData.description"></textarea>
					</div>
				</div>
				
				<div class="form-group">
					<label class="col-md-5 control-label"> BC Amount({{companyCurrency}})
						<span style="color: red;">*</span>
					</label>
					<div class="col-md-7">
						<input type="text" class="form-control input-sm" ng-model="surveyInvoiceData.bcAmount"
							name="Amount" ng-keyup="amountCalculation(surveyInvoiceData.bcAmount)" validation="numeric|required" ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" friendly-name="BC Amount" />
					</div>
				</div>
				
		  </div>
	</div>
    <div class="table-responsive clear">
	 	<div class="row">
	     <div class="col-sm-12 col-md-12 col-lg-12">
	      <div class="content">
	      	<div class="form-actions">
	        <div class="row">
	         <div class="col-md-12">
	          <button class="btn btn-success" type="button" ng-if="!edit && !isApprove" ng-click="submit(surveyInvoiceForm)" >
	           <i class="fa fa-save"></i>
	           Save
	          </button>
	          <button class="btn btn-success" type="button" ng-if="edit" ng-click="submit(surveyInvoiceForm)" >
	           <i class="fa fa-save"></i>
	           Update
	          </button>
	          <button class="btn btn-success" type="button" ng-if="isApprove" ng-click="approveSurveyorInvoice(surveyInvoiceData)" >
	           <i class="fa fa-save"></i>
	           Approve
	          </button>
	          <button class="btn btn-danger" ng-click="cancel()" type="button">
	           <i class="fa fa-close"></i>
	           Cancel
	          </button>
	         </div>
	        </div>
	       </div>
	      </div>
	     </div>
	    </div>      
	</div>    <!-- /table-responsive -->	 
   </form>
  </div>
 </div>
</div>