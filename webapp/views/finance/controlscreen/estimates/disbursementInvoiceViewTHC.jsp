<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<style>
table.dataTable thead .sorting:after {
 content: "";
}

.main_container {
 overflow: auto;
}

.datetimepicker {
 width: auto;
}

select {
 -webkit-appearance: none;
 padding: 0;
 text-indent: 8px;
 padding: 0 !important;
}


.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
 {
 background:white !important;
 background-color: white !important;
 border: 0px !important;
}

.b-grey {
 border: 0px !important;
}

.i-checks input[disabled]+i:before, fieldset[disabled] .i-checks input+i:before {
    background-color: #0d9488;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
    max-width: 100%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
.bootstrap-datetimepicker-widget{
 z-index:10000 !important;
}
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
<div class="panel-heading panel-heading-form font-bold">
Success - PIA Generated Successfully!  -   

 <label class="form-label-control text-left font-bold"
   ng-bind="purchaseInvoiceData.puchaseInvoiceNo" ></label>
 
</div>  

<!--  <label class="form-label-control text-left font-bold" -->
<!--    ng-bind="purchaseInvoiceData.puchaseInvoiceNo" ></label> -->
    <div class="panel-body">
       <form name="purchaseInvoiceForm" class="form-horizontal" >
        <div class="row book-widget-row">
       <div class="col-sm-12 col-md-4 col-lg-4">
        <fieldset ng-disabled="viewDisable">
        
         <div class="form-group">
          <label class="col-md-5 control-label bold"> Company </label>
          <div class="col-md-7">
          <label class="form-label-control text-left" ng-bind="purchaseInvoiceData.companyName"></label>
          </div>
         </div>
         <input type="hidden" value="${form_code}" id="form_code_id">
         

                  <div class="form-group">
          <label class="col-md-5 control-label bold"> Party Invoice No </label>
          <div class="col-md-7">
          <label class=" control-label text-left" ng-bind="purchaseInvoiceData.partyInvoiceNo"></label>
          </div>
         </div>


           <div class="form-group">
          <label class="col-md-5 control-label bold"> Currency </label>
          <div class="col-md-7">
           <label class="control-label text-left" ng-bind="purchaseInvoiceData.currency"></label>
          </div>
         </div>

                  <div class="form-group">
                    <label class="control-label col-md-5 bold">Description</label>
                    <div class="col-md-7">
                   <label class="control-label text-left" ng-bind="purchaseInvoiceData.description"></label>
                   </div>
                  </div>
   <!--  <div class="form-group">
                    <label class="control-label col-md-5 bold">Remarks</label>
                    <div class="col-md-7">
                   <label class="control-label text-left" ng-bind="purchaseInvoiceData.remarks"></label>
                   </div>
                  </div> -->
        </fieldset>
       </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
        <fieldset ng-disabled="viewDisable">
        
         <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5 bold">Invoice Date</label>
                    <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.puchaseInvoiceDate"></label>
                  </div>
                  
         
         <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5 bold">Party Invoice Date</label>
                    <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.partyInvoiceDate"></label>
                  </div>

         <div class="form-group">
           <label class="col-md-5 control-label bold"> Exchange Rate </label>
           <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.exchangeRate"></label>
         </div>

         <div class="form-group">
          <label class="col-md-5 control-label bold"> TC Amount</label>
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.tcAmount"></label>
         </div>

                 </fieldset>
       </div>
           <div class="col-sm-12 col-md-4 col-lg-4">
         <fieldset ng-disabled="viewDisable">
         <div class="form-group">
          <label class="col-md-5 control-label bold"> Agent </label>
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.supplierName"></label>
         </div>
         
           <div class="form-group">
          <label class="col-md-5 control-label bold"> Purchase Order No </label>
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.purchaseOrderNo"></label>
         </div>

            <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5 bold">Due Date</label>
                    <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.dueDate"></label>
                  </div>

         <div class="form-group">
          <label class="col-md-5 control-label bold"> BC Amount</label>
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.bcAmount"></label>
         </div>
         
         </fieldset>

         </div>
      </div>
      <div class="table-responsive clear">
           <table class="table table-striped b-t b-light">
             <thead>
                <tr>
                 <th colspan=1  class="width_13 text-center">Company</th>
                 <th colspan=1  class="width_13 text-center">Account Name</th>
                  <th colspan=1 class="width_15 text-center">Sub Account Code</th>
                 <th colspan=1  class="width_10 text-center">Voyage</th>
                 <th colspan=1  class="width_10 text-center">Port</th>
                 <th colspan=1  class="width_10 text-center">Est Amt</th>
                 <th colspan=1  class="width_13 text-center" ng-if="purchaseInvoiceData.puchaseInvoiceNo.indexOf('PDA') !== -1">Partial Alloc</th>
                 <th colspan=1 class=" width_8 text-center">Currency</th>
                 <th colspan=1 class=" width_8 text-center">Rate</th>
                 <th colspan=1 class="width_8 text-center">TC Amt</th>
                 <th colspan=1 class="width_8 text-center">BC Amt</th>
                  <th colspan=1 class="width_8 text-center">Remarks</th>
               </tr>
             </thead>
             <tbody ng-repeat="(trIndex, row) in purchaseInvoiceData.purchaseInvoiceDetail"  ng-controller="tableCtrl1">
              <tr>

         <td>
          <label class="col-md-7 " ng-bind="row.companyName"></label>
         </td>

         <td>
          <label class="col-md-7 " ng-bind="row.accountHeadName"></label>
         </td>
         <td style="padding: 0px;">
          <selectivity list="row.subAcctList" class="form-control input-sm" property="row.subAccountCode" id="subAcctCode{{trIndex}}"
          ng-model="row.subAccountCode" name ="subAccountCode{{trIndex}}" disabled="true" style="padding: 0px;"></selectivity>
         </td>
         <td>
          <label class="col-md-7 " ng-bind="row.voyageCode"></label>
         </td>

               <td> 
                <label class="col-md-7 " ng-bind="row.portCode"></label>
               </td>
               
               
                <td> 
                <label class="col-xs-10 padding-0" ng-bind="row.estAmount"></label>
                 <div class="col-xs-2 padding-left-0 padding-right-0" ng-if="row.estAmount>0">
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesInfo(row)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
               </td>
               <td class="text-center" ng-if="purchaseInvoiceData.puchaseInvoiceNo.indexOf('PDA') !== -1">
		          <span ng-if="row.status == 'P'">
		          	<label class="i-checks m-b-none"> <input type="checkbox" id="allocType{{trIndex}}" disabled checked><i></i></label>
		          </span>
		          <span ng-if="row.status == 'A'">
		          	<label class="i-checks m-b-none"> <input type="checkbox" id="allocType{{trIndex}}" disabled><i></i></label>
		          </span>
	           </td>
               <td>
                <label class="col-md-7 " ng-bind="row.currency"></label>
               </td>
               <td> 
                <label class="col-md-7 " ng-bind="row.exchangeRate"></label>
               </td>
               
               <td> 
                 <label class="col-md-7 " ng-bind="row.tcAmount"></label>
               </td>
               <td> 
                <label class="col-md-7 " ng-bind="row.bcAmount"></label>
               </td>
<td> 
                <label class="col-md-7 " ng-bind="row.remarks"></label>
               </td>
             </tr>
             
             <tr>
               <td colspan="12">
                <div class="col-sm-12">
                <!-- Attributes list -->
                <!-- <div class="col-sm-3" >
                <label class="col-md-5 control-label"> Attriutes </label>
                </div> -->
                <div class="col-sm-2 padding-top-5" ng-if="row.isVoyage">
           <label class="col-md-5 control-label bold"> Voyage

           </label>
           <div class="col-md-7">
                    <label class="col-md-7 w-s-no line-height-30" ng-bind="row.voyageCode"></label>
               </div>
          </div>
                <div class="col-sm-2 padding-top-5" ng-if="row.isVessel">
           <label class="col-md-5 control-label bold"> Vessel

           </label>
           <div class="col-md-7">
                      <label class="col-md-7 line-height-30" ng-bind="row.vesselName"></label>
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isService">
           <label class="col-md-5 control-label bold"> Service

           </label>
           <div class="col-md-7">
                        <label class="col-md-7 line-height-30" ng-bind="row.sectorName"></label>
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isEmployee">
           <label class="col-md-5 control-label bold"> Employee

           </label>
           <div class="col-md-7">
                     <selectivity list="employeeList" property="row.employeeCode" id="employeeCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isPort">
           <label class="col-md-5 control-label bold"> Port

           </label>
           <div class="col-md-7">
                     <selectivity list="portList" property="row.portCode" id="portCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>

          <div class="col-sm-2 padding-top-5" ng-if="row.isPortSequence">
           <label class="col-md-5 control-label bold"> Port.Seq

           </label>
           <div class="col-md-7">
                    <input type="text" class="form-control input-sm"  id="PortSequence{{trIndex}}" ng-model="row.portSequence" name="PortSequence" ng-disabled="true"/>
               </div>
          </div>

          <div class="col-sm-2 padding-top-5" ng-if="row.isDepartment">
           <label class="col-md-5 control-label bold"> Department

           </label>
           <div class="col-md-7">
                     <selectivity list="departmentList" property="row.departmentCode" id="departmentCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>

          <div class="col-sm-2 padding-top-5" ng-if="row.isAgent">
           <label class="col-md-5 control-label bold"> Agent

           </label>
           <div class="col-md-7">
                     <selectivity list="agentList" property="row.agentCode" id="agentCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>

          <div class="col-sm-2 padding-top-5" ng-if="row.isLocation">
           <label class="col-md-5 control-label bold"> Location

           </label>
           <div class="col-md-7">
                       <selectivity list="countryList" property="row.countryCode" id="countryCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isCustomer">
           <label class="col-md-5 control-label bold"> Customer

           </label>
           <div class="col-md-7">
                       <selectivity list="customerList" property="row.customerCode" id="customerCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isSupplier">
           <label class="col-md-5 control-label bold"> Supplier

           </label>
           <div class="col-md-7">
                       <selectivity list="supplierList" property="row.supplierCode" id="supplierCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isDesignation">
           <label class="col-md-5 control-label bold"> Designation

           </label>
           <div class="col-md-7">
                       <selectivity list="designationList" property="row.designationCode" id="designationCode{{trIndex}}" disabled="true"></selectivity>
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isCostCenter">
           <label class="col-md-5 control-label bold"> CostCtr

           </label>
           <div class="col-md-7">
                       <input type="text" class="form-control input-sm"  id="CostCenter{{trIndex}}" ng-model="row.costCenter" name="CostCenter" ng-disabled="true" />
               </div>
          </div>
          <!--  commented for inter-company transaction -->
          <!-- <div class="col-sm-2 padding-top-5" ng-if="row.isCompany">
           <label class="col-md-5 control-label"> Company

           </label>
           <div class="col-md-7">
                       <selectivity list="companyList" property="row.companyCode" id="companyCode{{trIndex}}"></selectivity>
               </div>
          </div> -->
          <div class="col-sm-2 padding-top-5" ng-if="row.isQuantityGO">
           <label class="col-md-5 control-label bold">Qty(MT)GO</label>
           <div class="col-md-7">
                       <input type="text" class="form-control input-sm"  id="QuantityGO{{trIndex}}" ng-model="row.quantityGO" name="QuantityGO" ng-disabled="true" />
               </div>
          </div>
          <div class="col-sm-2 padding-top-5" ng-if="row.isQuantityFO">
           <label class="col-md-5 control-label bold">Qty(MT)FO</label>
           <div class="col-md-7">
                       <input type="text" class="form-control input-sm"  id="QuantityFO{{trIndex}}" ng-model="row.quantityFO" name="QuantityFO" ng-disabled="true" />
               </div>
          </div>
          </div>
            </td>
             </tr>
             </tbody>
           </table>
           <div class="col-sm-12 col-md-12 col-lg-12">
                <div class="col-md-12">
                <fieldset ng-disabled="viewDisable">
          <div class="form-group">
          <label class="col-md-2 control-label bold"> Estimate Total
          </label>
           <div class="col-md-2">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.estAmt" readonly
           name="TC Total" placeholder="0.0">
          </div>
          
          <label class="col-md-2 control-label bold">  Total Difference
          </label>
           <div class="col-md-1">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.estAmtDifference" readonly
           name="TC Total" placeholder="0.0">
          </div>
             <label class="col-md-1 control-label bold">  Total
          </label>
          <div class="col-md-2">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.tcAmount" readonly
           name="TC Total" placeholder="0.0">
          </div>
          
          <div class="col-md-2">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.bcAmount" readonly
           name="BC Total" placeholder="0.0">
          </div>
          
         </div>
        </fieldset>
        </div>
        
        
             </div>
             
             
             
             <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
            <div class="content">
              <div class="form-actions">
           <div class="row">
            <div class="col-md-12">
             
              <button class="btn btn-success"
              class="btn btn-success" ng-click="print(purchaseInvoiceData.puchaseInvoiceNo)">
              Print
             </button>
             
             <button class="btn btn-danger"
              class="btn btn-success" ng-click="cancel()">
              <i class="fa fa-close"></i> Cancel
             </button>
             
             <security:authorize access="hasRole('F0403_${approve}')">
             <button class="btn btn-success" ng-if="purchaseInvoiceData.puchaseInvoiceNo.indexOf('PDA') !== -1"
              class="btn btn-success" ng-click="approve(purchaseInvoiceData.puchaseInvoiceNo,purchaseInvoiceData.puchaseInvoiceDate)">
              Approve
             </button>
             
             <button class="btn btn-danger" ng-if="purchaseInvoiceData.puchaseInvoiceNo.indexOf('PDA') !== -1"
              class="btn btn-success" ng-click="reject(purchaseInvoiceData.puchaseInvoiceNo)">
              <i class="fa fa-close"></i> Reject
             </button>
             </security:authorize>
            </div>
           </div>
          </div><!-- /form-actions -->
         </div>
        </div>
       </div>
           </div> <!-- /table-responsive --> 
     </form>
    </div> <!-- /panel-body -->
   </div> <!-- /panel-default -->
  </div>
 </div>
</div>
<script type="text/ng-template" id="approveVoyageProviAlloc">  
 
<div class="wrapper-md" style="height:168px;">
  <div class="panel-body padding-0">
    <div class="row">
	<legend>Invoice Date </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<div class="input-group input-append date" id="invoiceApprovedDate">
				<input type="text" class="form-control input-sm" name="approvedDate" id="approvedDate"
				ng-model="purchaseInvoiceData.puchaseInvoiceDate" placeholder='dd/mm/yyyy' />
				<span class="input-group-addon add-on">
				<span class="glyphicon glyphicon-calendar"></span>
				</span>
		    </div>
		</div>   
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" id="approveBtn" ng-click="confirmDialog()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="chargesInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Voucher No</th>
        <th>Naration</th>
        <th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>{{charges.invoiceNo}}</td>
		<td>{{charges.remarks}}</td>
		<td>{{charges.estBcAmountTotal | number:3}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm" ng-model="estTotal | number:3" disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  