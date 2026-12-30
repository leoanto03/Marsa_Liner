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

#loading-bar-spinner {
   pointer-events: all;

  border: none;
  
  width: 100%;
  height: 100%;

  cursor: wait;
  
    background-color: rgba(0, 0, 0, 0.6);
  
   left:0px !important;
   top:0% !important
  
}
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="wrapper-md">
    <div class="panel panel-default panel-default-form">
      <%@include file="/views/layout/panel-header-form.jsp"%>
      <div class="panel-body">
       <form name="purchaseInvoiceForm" class="form-horizontal" >
        <div class="row book-widget-row">
       <div class="col-sm-12 col-md-4 col-lg-4">
        <fieldset ng-disabled="viewDisable">
        
        <div class="form-group">
										<label class="col-md-5 control-label bold"> Invoice No
										</label>
										<div class="col-md-7">
											<label class="form-label-control"
												ng-bind="purchaseInvoiceData.puchaseInvoiceNo"></label>
										</div>
									</div> 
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
                  
                   <!-- ADDED BY SUGAND REQUESTED BY AKHIL AND KISHORE -->
                   <div class="form-group">
                    <label for="inputPassword" class="control-label col-md-5 bold" >File<span style="color: red;">*</span></label>
                   <div class="col-md-7" ng-if = "purchaseInvoiceData.disbursementCodeNew=='NO'">
                    <div class="" ng-repeat="(tIndex, filelist) in purchaseInvoiceData.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
												href="vpaPath/{{filelist.piaNo}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> 
												<div ng-if="filelist.piaNo!=''">
												{{tIndex+1}} )
												<a href="vpaPath/{{filelist.piaNo}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
													</div>
											<!-- <div ng-if="filelist.piaNo!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div> -->
							
							</div>
                   </div>
                   
                   <div class="col-md-7" ng-if = "purchaseInvoiceData.disbursementCodeNew=='YES'">
                    <div class="" ng-repeat="(tIndex, filelist) in purchaseInvoiceData.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/{{purchaseInvoiceData.disbursementCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> 
												<div ng-if="purchaseInvoiceData.disbursementCode!=''">
												{{tIndex+1}} )
												<a href="filePath/{{purchaseInvoiceData.disbursementCode}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
													</div>
							
							</div>
                   </div>
                   
                  </div>
		
                  <!-- END -->
                  
                  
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
                    <label class="col-md-7 control-label text-left" ng-bind="puchaseInvoiceDateView"></label>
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
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.tcAmount | number:3"></label>
         </div>

		 <div class="form-group">
		  <label class="col-md-5 control-label bold"> Local Amount (AED)</label>
		  <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.localAmount | number:3"></label>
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
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.bcAmount | number:3"></label>
         </div>
         
              <div class="form-group">
          <label class="col-md-5 control-label bold">Creation Date</label>
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.createdt"></label>
         </div>
         
              <div class="form-group">
          <label class="col-md-5 control-label bold"> Approved Date</label>
          <label class="col-md-7 control-label text-left" ng-bind="purchaseInvoiceData.posteddate"></label>
         </div>
         </fieldset>

         </div>
      </div>
      <div class="table-responsive clear">
           <table class="table table-striped b-t b-light">
             <thead>
                <tr>
                 <th colspan=1  class="width_13 text-center">Company<span style="color: red;">*</span></th>
                 <th colspan=1  class="width_13 text-center">Account Name<span style="color: red;">*</span></th>
                  <th colspan=1 class="width_15 text-center">Sub Account Code</th>
                 <th colspan=1  class="width_10 text-center">Voyage</th>
                 <th colspan=1  class="width_10 text-center">Port</th>
                  <th colspan=1  class="width_10 text-center">Corrected Est Amt</th>
                 <th colspan=1  class="width_10 text-center">Est Amt</th>
                 <th colspan=1  class="width_13 text-center">Partial Alloc</th>
                 <th colspan=1 class=" width_8 text-center">Currency<span style="color: red;">*</span></th>
                 <th colspan=1 class=" width_8 text-center">Rate<span style="color: red;">*</span></th>
                 <th colspan=1 class="width_8 text-center">Local Amt (AED)<span style="color: red;">*</span></th>
                 <th colspan=1 class="width_8 text-center">TC Amt<span style="color: red;">*</span></th>
                 <th colspan=1 class="width_8 text-center">BC Amt<span style="color: red;">*</span></th>
                  <th colspan=1 class="width_8 text-center">Remarks<span style="color: red;">*</span></th>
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
                
                 <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050005'  && (row.estAmount>0 || row.sysBcAmount>0) &&row.portChargeStatus">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesInfo1(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 
                 <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050001'&& row.estAmount>0 &&row.agencyChargeStatus">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprAgencyInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050002'&&row.otherChargeStatus">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprOtherInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 
                  <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050004'&&row.THCChargeStatus
                  &&(row.portCode.indexOf('PSA') > -1 
                                            || row.portCode.indexOf('CNXMN') > -1
                                            || row.portCode.indexOf('CNHUA') > -1
                                            || row.portCode.indexOf('CNSHA') > -1
                                            || row.portCode.indexOf('CNNGB') > -1
                                            || row.portCode.indexOf('KRINC') > -1
                                            || row.portCode.indexOf('KRPUS') > -1
                                            || row.portCode.indexOf('KRKAN') > -1
                                            || row.portCode.indexOf('CNTSN') > -1
                                            || row.portCode.indexOf('CNTAO') > -1
                                            || row.portCode.indexOf('CNSHK') > -1
                                            || row.portCode.indexOf('CNXGG') > -1)">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprTHCInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                 
                   <div class="col-md-2" style="padding:5px;" ng-if="row.portCode!=''&&row.accountHeadCode=='20050017'&&row.TSTHCChargeStatus
                  && (row.portCode.indexOf('SARGT') > -1 
                                            || row.portCode.indexOf('SASCT') > -1
                                            || row.portCode.indexOf('NCT') > -1
                                            || row.portCode.indexOf('SAJED') > -1)">
           
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesOprTSTHCInfo(row,trIndex)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
               </td>
               
                 <td> 
                <label class="col-xs-10 padding-0" ng-bind="row.sysBcAmount | number:3"></label>
                 <!-- <div class="col-xs-2 padding-left-0 padding-right-0" ng-if="row.sysBcAmount>0">
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="chargesInfo(row)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div> -->
               </td>
               
                <td> 
                <label class="col-xs-10 padding-0" ng-bind="row.estAmount | number:3"></label>
                 <div class="col-xs-2 padding-left-0 padding-right-0" ng-if="row.estAmount>0 || row.sysBcAmount>0">
                 	<i class="fa fa-info-circle text-primary" style="cursor:pointer;" ng-click="check(row)" data-toggle="tooltip" data-original-title="Info" tooltip></i>
                 </div>
                   <div class="col-xs-2 padding-left-0 padding-right-0" ng-if="row.estAmount>0">
                 <i class="fa fa-info-circle text-primary" style="cursor:pointer;color:red" ng-click="allocateCheck(row)" data-toggle="tooltip" data-original-title="Allocated Info" tooltip></i>
                 </div>
                  <a id="tbPortExcelExport" style="display: none" href={{disbursementAccount.filePath}} download={{disbursementAccount.fileName}}></a>
 											
                <!--  <a id="tbPortExcelExport" style="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a> -->
               </td>
               <td class="text-center"">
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
			     <label class="col-md-7 " ng-bind="row.localAmt | number:3"></label>
			   </td>
			   
               <td> 
                 <label class="col-md-7 " ng-bind="row.tcAmount | number:3"></label>
               </td>
               <td> 
                <label class="col-md-7 " ng-bind="row.bcAmount | number:3"></label>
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
          <label class="col-md-1 control-label bold"> Estimate Total
          </label>
           <div class="col-md-1">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.estAmt | number:3" readonly
           name="TC Total" placeholder="0.0">
          </div>
          
          <label class="col-md-2 control-label bold">  Total Difference
          </label>
           <div class="col-md-1">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.estAmtDifference | number:3" readonly
           name="TC Total" placeholder="0.0">
          </div>
             <label class="col-md-1 control-label bold">  Total
          </label>
		  
		  <div class="col-md-2">
             <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.localAmount | number:3" readonly
             name="Local Total" placeholder="0.0">
            </div>
					
          <div class="col-md-2">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.tcAmount | number:3" readonly
           name="TC Total" placeholder="0.0">
          </div>
          
          <div class="col-md-2">
           <input type="text" class="form-control input-sm bold" ng-model="purchaseInvoiceData.bcAmount | number:3" readonly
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
  <script type="text/ng-template" id="chargesInfo1">  
 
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
  
   <script type="text/ng-template" id="allocatedchargesInfo">  
 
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
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in allocatedchargesList">
        <td>{{charges.invoiceNo}}</td>
		<td>{{charges.remarks}}</td>
		<td>{{charges.estBcAmountTotal | number:3}}</td>
       </tr>
      </tbody>
     </table>   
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
 
  <script type="text/ng-template" id="thcCost">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
		<tr ng-if="port == 'PSA'">
		<th></th>
        <th class="text-center" colspan="3">Regular</th>
		<th class="text-center" colspan="3">Transhipment</th>
		<th></th>
		<th></th>
       </tr>
       <tr>
        <th>Container Type</th>
        <th>Cost</th>
        <th>Export</th>
		<th>Import</th>
		<th ng-if="port == 'PSA'">Cost</th>
        <th ng-if="port == 'PSA'">Export</th>
		<th ng-if="port == 'PSA'">Import</th>
		<th>Total No of Containers</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20E}}</td>
		<td align="right">{{charges.m20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Its}}</td>

		<td align="right">{{charges.m20T}}</td>
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40E}}</td>
		<td align="right">{{charges.m40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Its}}</td>

		<td align="right">{{charges.m40T}}</td>
		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45E}}</td>
		<td align="right">{{charges.m45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Its}}</td>

		<td align="right">{{charges.m45T}}</td>
		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20E}}</td>
		<td align="right">{{charges.d20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Its}}</td>

		<td align="right">{{charges.d20T}}</td>
		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40E}}</td>
		<td align="right">{{charges.d40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Its}}</td>

		<td align="right">{{charges.d40T}}</td>
		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45E}}</td>
		<td align="right">{{charges.d45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Its}}</td>

		<td align="right">{{charges.d45T}}</td>
		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20E}}</td>
		<td align="right">{{charges.r20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Its}}</td>

		<td align="right">{{charges.r20T}}</td>
		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40E}}</td>
		<td align="right">{{charges.r40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Its}}</td>

		<td align="right">{{charges.r40T}}</td>
		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20E}}</td>
		<td align="right">{{charges.oog20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Its}}</td>

		<td align="right">{{charges.oog20T}}</td>
		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40E}}</td>
		<td align="right">{{charges.oog40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Its}}</td>

		<td align="right">{{charges.oog40T}}</td>
		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>RI20</td>
		<td align="right">{{charges.ri20C}}</td>
		<td align="right">{{charges.ri20E}}</td>
		<td align="right">{{charges.ri20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Its}}</td>

		<td align="right">{{charges.ri20T}}</td>
		<td align="right">{{charges.ri20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>RI40</td>
		<td align="right">{{charges.ri40C}}</td>
		<td align="right">{{charges.ri40E}}</td>
		<td align="right">{{charges.ri40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Its}}</td>

		<td align="right">{{charges.ri40T}}</td>
		<td align="right">{{charges.ri40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MH40</td>
		<td align="right">{{charges.mh40C}}</td>
		<td align="right">{{charges.mh40E}}</td>
		<td align="right">{{charges.mh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Its}}</td>

		<td align="right">{{charges.mh40T}}</td>
		<td align="right">{{charges.mh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>DH40</td>
		<td align="right">{{charges.dh40C}}</td>
		<td align="right">{{charges.dh40E}}</td>
		<td align="right">{{charges.dh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Its}}</td>

		<td align="right">{{charges.dh40T}}</td>
		<td align="right">{{charges.dh40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>RH40</td>
		<td align="right">{{charges.rh40C}}</td>
		<td align="right">{{charges.rh40E}}</td>
		<td align="right">{{charges.rh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Its}}</td>

		<td align="right">{{charges.rh40T}}</td>
		<td align="right">{{charges.rh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.di20E}}</td>
		<td align="right">{{charges.di20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Its}}</td>

		<td align="right">{{charges.di20T}}</td>
		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.di40E}}</td>
		<td align="right">{{charges.di40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Its}}</td>

		<td align="right">{{charges.di40T}}</td>
		<td align="right">{{charges.di40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>IMCO 5.1 / 5.2 20</td>
		<td align="right">{{charges.imco20C}}</td>
		<td align="right">{{charges.imco20E}}</td>
		<td align="right">{{charges.imco20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Its}}</td>

		<td align="right">{{charges.imco20T}}</td>
		<td align="right">{{charges.imco20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>IMCO 5.1 / 5.2 40</td>
		<td align="right">{{charges.imco40C}}</td>
		<td align="right">{{charges.imco40E}}</td>
		<td align="right">{{charges.imco40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Its}}</td>

		<td align="right">{{charges.imco40T}}</td>
		<td align="right">{{charges.imco40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MI20</td>
		<td align="right">{{charges.mi20C}}</td>
		<td align="right">{{charges.mi20E}}</td>
		<td align="right">{{charges.mi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Its}}</td>

		<td align="right">{{charges.mi20T}}</td>
		<td align="right">{{charges.mi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MI40</td>
		<td align="right">{{charges.mi40C}}</td>
		<td align="right">{{charges.mi40E}}</td>
		<td align="right">{{charges.mi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Its}}</td>

		<td align="right">{{charges.mi40T}}</td>
		<td align="right">{{charges.mi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOGI20</td>
		<td align="right">{{charges.oogi20C}}</td>
		<td align="right">{{charges.oogi20E}}</td>
		<td align="right">{{charges.oogi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Its}}</td>

		<td align="right">{{charges.oogi20T}}</td>
		<td align="right">{{charges.oogi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>OOGI40</td>
		<td align="right">{{charges.oogi40C}}</td>
		<td align="right">{{charges.oogi40E}}</td>
		<td align="right">{{charges.oogi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Its}}</td>

		<td align="right">{{charges.oogi40T}}</td>
		<td align="right">{{charges.oogi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>General Mertic</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.generalMertic}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>STEVEDORE</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.stevedore}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>MUNTAJAT CARGO</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.muntajatCargoA}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total | number:3"  disabled>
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
  
  <script type="text/ng-template" id="agencyFees">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th></th>
        <th align="right">Containers Count</th>
        <th align="right">RATE PER BOX / TUES</th>
		<th align="right">TOTAL</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_import20}}</td> 
		<td align="right">{{charges.mty_imports_rate}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
		<td>40'</td>
		<td align="right">{{charges.mty_import40}}</td>
		<td align="right">{{charges.mty_imports_rate}}</td>
		<td align="right">{{charges.total_mty_import40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY EXPORT</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_export20}}</td>
		<td align="right">{{charges.mty_exports_rate}}</td>
		<td align="right">{{charges.total_mty_export20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>40'</td>
		<td align="right">{{charges.mty_export40}}</td>
		<td align="right">{{charges.mty_exports_rate}}</td>
		<td align="right">{{charges.total_mty_export40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>LADEN IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>20'</td>
		<td align="right">{{charges.laden_import20}}</td>
		<td align="right">{{charges.laden_imports_rate}}</td>
		<td align="right">{{charges.total_laden_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>40'</td>
		<td align="right">{{charges.laden_import40}}</td>
		<td align="right">{{charges.laden_imports_rate}}</td>
		<td align="right">{{charges.total_laden_import40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>Husbandry Fees</td>
		<td align="right"></td>
		<td align="right"></td>
		<td align="right">{{charges.husbandryFee}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate20}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>Husbandry Fees</td>
		<td align="right"></td>
		<td align="right"></td>
		<td align="right">{{charges.husbandryFee}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total | number:3"  disabled>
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
  
  <script type="text/ng-template" id="tsThc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Container Type</th>
        <th>Load/Discharge</th>
        <th> Shipment</th>
        <th> Count</th>
        <th> Rate</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
		<td>{{charges.containerType}}</td>
        <td>{{charges.loadType}}</td>
        <td>{{charges.shipment}}</td>
        <td>{{charges.qty}}</td>
        <td align="right">{{charges.rate | number:3}}</td>
		<td align="right">{{charges.totalAmount | number:3}}</td>
       </tr>
      </tbody>
     </table>   
    </div>

	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm text-right" ng-model="estTotal | number:3" disabled>
		</div>
	</div>
  	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">

<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right"  ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text" class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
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
  <script type="text/ng-template" id="porttariff123">
   
   <a href ng-model="tab =  1"  aria-controls="home" ></a>
  <br>
  <div ng-show="tab == 1">
   <div style="overflow: scroll; height: auto; width: 100% ;overflow-x:hidden;overflow-y:hidden">
              <div id="detailsdata" class="handsontable" ></div></div>
        </div>
</script>
<script type="text/ng-template" id="THCOther">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th align="center">Tariff Currency : {{THCList.currency}}</th>
        <th class="text-center" colspan="4">Regular</th>
</th>
		<th></th>
       </tr>		
<tr>
        <th align="center">Exchange Rate : {{THCList.exchangerate}}</th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
        
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
      
		<th class="text-center">Amount</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.m20l}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.m20d}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.m40l}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.m40d}}</td>	
	  
		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.m45l}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.m45d}}</td>	
	
		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.d20l}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.d20d}}</td>	
	   
		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.d40l}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.d40d}}</td>	
	  
		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.d45l}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.d45d}}</td>	
	
		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.r20l}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.r20d}}</td>	

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.r40l}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.r40d}}</td>	
	   
		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.oog20l}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.oog20d}}</td>	
	   

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.oog40l}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.oog40d}}</td>	
	   

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.imco20l}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.imco20d}}</td>	
	   

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.imco40l}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.imco40d}}</td>	
	   

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.flexi20l}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.flexi20d}}</td>	
	   

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.flexi40l}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.flexi40d}}</td>	
	   

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.di20l}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.di20d}}</td>	
	   

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.di40l}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.di40d}}</td>	
	   

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   

		<td align="right">{{THCList.muntajat}}</td>

       </tr>
<tr >
        <td align="center">ADMINISTRATION AND STAMP DUTY</td>
		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	

		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	
	   

		<td align="right">{{THCList.administrationAndStampDuty}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:3"  disabled>

		</div>
	</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right"  ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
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
  <script type="text/ng-template" id="THCOtherTerminal">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="4">Regular</th>
</th>
		<th></th>
       </tr>		
<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
        
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
      
		<th class="text-center">Amount</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	
	  
		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	
	
		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	
	   
		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	
	  
		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	
	
		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	
	   
		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	
	   

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	
	   

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	
	   

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	
	   

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	
	   

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	
	   

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	
	   

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	
	   

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   

		<td align="right">{{THCList.muntajat}}</td>

       </tr>
<tr >
        <td align="center">ADMINISTRATION AND STAMP DUTY</td>
		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	

		<td align="right">{{0}}</td>
		<td align="right">{{THCList.administrationAndStampDuty}}</td>	
	   

		<td align="right">{{THCList.administrationAndStampDuty}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:3"  disabled>

		</div>
	</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right"  ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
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
   <script type="text/ng-template" id="slotCostDtl">

<div class="modal-header bold"> Slot Cost Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
<div ng-if="slotCostDtlList.length == 0 || slotCostDtlObj.totalCost==0">

<span style="color:red;" class="bold">Slot cost details not found!. </span>

</div>
   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head" ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">

        <tr>
<th class="width_6">Quotation No.</th>
<th class="width_6">Customer</th>
<th class="width_6">Slot</th>
<th class="width_6" ng-if="slotCostDtlObj.m20>0">M20</th>
<th class="width_6" ng-if="slotCostDtlObj.m40>0">M40</th>
<th class="width_6" ng-if="slotCostDtlObj.m45>0">M45</th>
<th class="width_6" ng-if="slotCostDtlObj.d20>0">D20</th>
<th class="width_6" ng-if="slotCostDtlObj.d40>0">D40</th>
<th class="width_6" ng-if="slotCostDtlObj.d45>0">D45</th>
<th class="width_6" ng-if="slotCostDtlObj.r20>0">R20</th>
<th class="width_6" ng-if="slotCostDtlObj.r40>0">R40</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20>0">OOG20</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40>0">OOG40</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20>0">RI20</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40>0">RI40</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi20>0">FLEXI_20</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi40>0">FLEXI_40</th>
<th class="width_6" ng-if="slotCostDtlObj.im20>0">IMCO_20</th>
<th class="width_6" ng-if="slotCostDtlObj.im40>0">IMCO_40</th>
<th class="width_6" ng-if="slotCostDtlObj.oogSlotLoss>0">OOG Slot Loss</th>

<th class="width_6" ng-if="slotCostDtlObj.m20Rate>0">M20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m40Rate>0">M40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m45Rate>0">M45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d20Rate>0">D20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d40Rate>0">D40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d45Rate>0">D45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r20Rate>0">R20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r40Rate>0">R40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20Rate>0">OOG20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40Rate>0">OOG40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20Rate>0">RI20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40Rate>0">RI40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rev>0">Cost</th>
<th class="width_6" ng-if="slotCostDtlObj.rebate>0">Rebate</th>
<th class="width_6" ng-if="slotCostDtlObj.totalCost>0">Cost-Rebate</th>
           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack=='VERESK' " style="background-color:#98fb98 !important">
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>

     <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack!='VERESK' " >
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>
      

<tr ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">
         <td class="width_6 padding-text-align text-left " colspan="3" >          
            <span class="bold">Total</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0">
            <span class="bold">{{slotCostDtlObj.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span class="bold">{{slotCostDtlObj.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span class="bold">{{slotCostDtlObj.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span class="bold">{{slotCostDtlObj.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span class="bold">{{slotCostDtlObj.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span class="bold">{{slotCostDtlObj.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span class="bold">{{slotCostDtlObj.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span class="bold">{{slotCostDtlObj.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span class="bold">{{slotCostDtlObj.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span class="bold">{{slotCostDtlObj.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span class="bold">{{slotCostDtlObj.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span class="bold">{{slotCostDtlObj.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span class="bold">{{slotCostDtlObj.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span class="bold">{{slotCostDtlObj.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span class="bold">{{slotCostDtlObj.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span class="bold">{{slotCostDtlObj.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span class="bold">{{slotCostDtlObj.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span class="bold">{{slotCostDtlObj.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span class="bold">{{slotCostDtlObj.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span class="bold">{{slotCostDtlObj.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span class="bold">{{slotCostDtlObj.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span class="bold">{{slotCostDtlObj.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span class="bold">{{slotCostDtlObj.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span class="bold">{{slotCostDtlObj.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span class="bold">{{slotCostDtlObj.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span class="bold">{{slotCostDtlObj.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span class="bold">{{slotCostDtlObj.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span class="bold">{{slotCostDtlObj.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span class="bold">{{slotCostDtlObj.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtlObj.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right "  ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtlObj.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span class="bold">{{slotCostDtlObj.totalCost}}</span>            
         </td>
	
        </tr>
       </tbody>
 
    </table>
<br>
 <span style="width: 15px; height: 15px; float: left; background-color:#98fb98 !important"></span><span>
           * VERESK LOADING.</span>
<br>
   </div> 
  </div>
 </div> 
</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount| number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
		</div>
	</div>


<div class="modal-footer">

 
 <button class="btn btn-danger" align="middle" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
 <script type="text/ng-template" id="agencyCrc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>		<legend class="text-center" colspan="6" >{{head}}</legend>
</tr>
		<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
		<th></th>
       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20R}}</td>	

		<td align="right">{{charges.m20CD}}</td>
		<td align="right">{{charges.m20RD}}</td>	
	
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40R}}</td>

		<td align="right">{{charges.m40CD}}</td>
		<td align="right">{{charges.m40RD}}</td>

		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45R}}</td>

		<td align="right">{{charges.m45CD}}</td>
		<td align="right">{{charges.m45RD}}</td>

		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20R}}</td>

		<td align="right">{{charges.d20CD}}</td>
		<td align="right">{{charges.d20RD}}</td>

		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40R}}</td>

		<td align="right">{{charges.d40CD}}</td>
		<td align="right">{{charges.d40RD}}</td>

		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45R}}</td>

		<td align="right">{{charges.d45CD}}</td>
		<td align="right">{{charges.d45RD}}</td>

		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20R}}</td>

		<td align="right">{{charges.r20CD}}</td>
		<td align="right">{{charges.r20RD}}</td>

		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40R}}</td>

		<td align="right">{{charges.r40CD}}</td>
		<td align="right">{{charges.r40RD}}</td>

		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20R}}</td>

		<td align="right">{{charges.oog20CD}}</td>
		<td align="right">{{charges.oog20RD}}</td>

		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40R}}</td>

		<td align="right">{{charges.oog40CD}}</td>
		<td align="right">{{charges.oog40RD}}</td>

		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 20</td>
		<td align="right">{{charges.imco_20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.imco_20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.imco_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 40</td>
		<td align="right">{{charges.imco_40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.imco_40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.imco_40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 20</td>
		<td align="right">{{charges.flexi_20C}}</td>
		<td align="right">{{charges.flexi_20R}}</td>

		<td align="right">{{charges.flexi_20CD}}</td>
		<td align="right">{{charges.flexi_20RD}}</td>

		<td align="right">{{charges.flexi_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 40</td>
		<td align="right">{{charges.flexi_40C}}</td>
		<td align="right">{{charges.flexi_40R}}</td>

		<td align="right">{{charges.flexi_40CD}}</td>
		<td align="right">{{charges.flexi_40RD}}</td>

		<td align="right">{{charges.flexi_40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.di20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.di40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.di40A}}</td>
       </tr>

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text"  class="form-control input-sm text-right" ng-model="total | number:3"  disabled>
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
   
  <script type="text/ng-template" id="THC">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend class="text-center"> Terminal Handling Charges </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
<tr>
        <th></th>
        <th class="text-center" colspan="4">Regular</th>
        <th class="text-center" colspan="4">Transhipment
</th>
		<th></th>
       </tr>		
<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
		<th></th>

       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>

       </tr>
      </thead>
      <tbody class="dataTables-Main-Body"  >
<tr>
        <td align="center">M20 </td>
		<td align="right">{{THCList.import_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	

		<td align="right">{{THCList.export_m20}}</td>
		<td align="right">{{THCList.lcm20}}</td>	
	   
        <td align="right">{{Transhipment.import_m20}}</td>
		<td align="right">{{Transhipment.lcm20}}</td>	

		<td align="right">{{Transhipment.export_m20}}</td>
		<td align="right">{{Transhipment.lcm20}}</td>	
	
		<td align="right">{{THCList.m20_rate}}</td>

       </tr>
<tr >
        <td align="center">M40</td>
		<td align="right">{{THCList.import_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	

		<td align="right">{{THCList.export_m40}}</td>
		<td align="right">{{THCList.lcm40}}</td>	
	   
        <td align="right">{{Transhipment.import_m40}}</td>
		<td align="right">{{Transhipment.lcm40}}</td>	

		<td align="right">{{Transhipment.export_m40}}</td>
		<td align="right">{{Transhipment.lcm40}}</td>	

		<td align="right">{{THCList.m40_rate}}</td>

       </tr>
<tr >
        <td align="center">M45</td>
				<td align="right">{{THCList.import_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	

		<td align="right">{{THCList.export_m45}}</td>
		<td align="right">{{THCList.lcm45}}</td>	
	   
        <td align="right">{{Transhipment.import_m45}}</td>
		<td align="right">{{Transhipment.lcm45}}</td>	

		<td align="right">{{Transhipment.export_m45}}</td>
		<td align="right">{{Transhipment.lcm45}}</td>	

		<td align="right">{{THCList.m45_rate}}</td>

       </tr>
 <tr >
        <td align="center">D20</td>
		<td align="right">{{THCList.import_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	

		<td align="right">{{THCList.export_d20}}</td>
		<td align="right">{{THCList.lcd20}}</td>	
	   
        <td align="right">{{Transhipment.import_d20}}</td>
		<td align="right">{{Transhipment.lcd20}}</td>	

		<td align="right">{{Transhipment.export_d20}}</td>
		<td align="right">{{Transhipment.lcd20}}</td>	 

		<td align="right">{{THCList.d20_rate}}</td>

       </tr>
 <tr >
        <td align="center">D40</td>
		<td align="right">{{THCList.import_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	

		<td align="right">{{THCList.export_d40}}</td>
		<td align="right">{{THCList.lcd40}}</td>	
	   
        <td align="right">{{Transhipment.import_d40}}</td>
		<td align="right">{{Transhipment.lcd40}}</td>	

		<td align="right">{{Transhipment.export_d40}}</td>
		<td align="right">{{Transhipment.lcd40}}</td>	 

		<td align="right">{{THCList.d40_rate}}</td>

       </tr>
<tr >
        <td align="center">D45</td>
		<td align="right">{{THCList.import_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	

		<td align="right">{{THCList.export_d45}}</td>
		<td align="right">{{THCList.lcd45}}</td>	
	   
        <td align="right">{{Transhipment.import_d45}}</td>
		<td align="right">{{Transhipment.lcd45}}</td>	

		<td align="right">{{Transhipment.export_d45}}</td>
		<td align="right">{{Transhipment.lcd45}}</td>	

		<td align="right">{{THCList.d45_rate}}</td>

       </tr>
<tr>
        <td align="center">R20</td>
		<td align="right">{{THCList.import_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	

		<td align="right">{{THCList.export_r20}}</td>
		<td align="right">{{THCList.lcr20}}</td>	
	   
        <td align="right">{{Transhipment.import_r20}}</td>
		<td align="right">{{Transhipment.lcr20}}</td>	

		<td align="right">{{Transhipment.export_r20}}</td>
		<td align="right">{{Transhipment.lcr20}}</td>

		<td align="right">{{THCList.r20_rate}}</td>

       </tr>
<tr >
        <td align="center">R40</td>
		<td align="right">{{THCList.import_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	

		<td align="right">{{THCList.export_r40}}</td>
		<td align="right">{{THCList.lcr40}}</td>	
	   
        <td align="right">{{Transhipment.import_r40}}</td>
		<td align="right">{{Transhipment.lcr40}}</td>	

		<td align="right">{{Transhipment.export_r40}}</td>
		<td align="right">{{Transhipment.lcr40}}</td>

		<td align="right">{{THCList.r40_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG20</td>
		<td align="right">{{THCList.import_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	

		<td align="right">{{THCList.export_oog20}}</td>
		<td align="right">{{THCList.lcoog20}}</td>	
	   
        <td align="right">{{Transhipment.import_oog20}}</td>
		<td align="right">{{Transhipment.lcoog20}}</td>	

		<td align="right">{{Transhipment.export_oog20}}</td>
		<td align="right">{{Transhipment.lcoog20}}</td>

		<td align="right">{{THCList.oog20_rate}}</td>

       </tr>
<tr >
        <td align="center">OOG40</td>
		<td align="right">{{THCList.import_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	

		<td align="right">{{THCList.export_oog40}}</td>
		<td align="right">{{THCList.lcoog40}}</td>	
	   
        <td align="right">{{Transhipment.import_oog40}}</td>
		<td align="right">{{Transhipment.lcoog40}}</td>	

		<td align="right">{{Transhipment.export_oog40}}</td>
		<td align="right">{{Transhipment.lcoog40}}</td>

		<td align="right">{{THCList.oog40_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 20</td>
		<td align="right">{{THCList.import_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	

		<td align="right">{{THCList.export_imco20}}</td>
		<td align="right">{{THCList.lcimco20}}</td>	
	   
        <td align="right">{{Transhipment.import_imco20}}</td>
		<td align="right">{{Transhipment.lcimco20}}</td>	

		<td align="right">{{Transhipment.export_imco20}}</td>
		<td align="right">{{Transhipment.lcimco20}}</td>

		<td align="right">{{THCList.im20_rate}}</td>

       </tr>
<tr>
        <td align="center">IMCO 40</td>
		<td align="right">{{THCList.import_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	

		<td align="right">{{THCList.export_imco40}}</td>
		<td align="right">{{THCList.lcimco40}}</td>	
	   
        <td align="right">{{Transhipment.import_imco40}}</td>
		<td align="right">{{Transhipment.lcimco40}}</td>	

		<td align="right">{{Transhipment.export_imco40}}</td>
		<td align="right">{{Transhipment.lcimco40}}</td>

		<td align="right">{{THCList.im40_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 20</td>
		<td align="right">{{THCList.import_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	

		<td align="right">{{THCList.export_flexi20}}</td>
		<td align="right">{{THCList.lcflexi20}}</td>	
	   
        <td align="right">{{Transhipment.import_flexi20}}</td>
		<td align="right">{{Transhipment.lcflexi20}}</td>	

		<td align="right">{{Transhipment.export_flexi20}}</td>
		<td align="right">{{Transhipment.lcflexi20}}</td>

		<td align="right">{{THCList.flexi20_rate}}</td>

       </tr>
<tr >
        <td align="center">FLEXI 40</td>
		<td align="right">{{THCList.import_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	

		<td align="right">{{THCList.export_flexi40}}</td>
		<td align="right">{{THCList.lcflexi40}}</td>	
	   
        <td align="right">{{Transhipment.import_flexi40}}</td>
		<td align="right">{{Transhipment.lcflexi40}}</td>	

		<td align="right">{{Transhipment.export_flexi40}}</td>
		<td align="right">{{Transhipment.lcflexi40}}</td>

		<td align="right">{{THCList.flexi40_rate}}</td>

       </tr>
 <tr >
        <td align="center">DI20</td>
		<td align="right">{{THCList.import_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	

		<td align="right">{{THCList.export_di20}}</td>
		<td align="right">{{THCList.lcdi20}}</td>	
	   
        <td align="right">{{Transhipment.import_di20}}</td>
		<td align="right">{{Transhipment.lcdi20}}</td>	

		<td align="right">{{Transhipment.export_di20}}</td>
		<td align="right">{{Transhipment.lcdi20}}</td>

		<td align="right">{{THCList.di20_rate}}</td>

       </tr>
<tr >
        <td align="center">DI40</td>
		<td align="right">{{THCList.import_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	

		<td align="right">{{THCList.export_di40}}</td>
		<td align="right">{{THCList.lcdi40}}</td>	
	   
        <td align="right">{{Transhipment.import_di40}}</td>
		<td align="right">{{Transhipment.lcdi40}}</td>	

		<td align="right">{{Transhipment.export_di40}}</td>
		<td align="right">{{Transhipment.lcdi40}}</td>

		<td align="right">{{THCList.di40_rate}}</td>

       </tr>
<tr >
        <td align="center">General Mertic</td>
		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	

		<td align="right">{{THCList.general_mertic}}</td>
		<td align="right">{{THCList.general_mertic}}</td>	
	   
        <td align="right">{{Transhipment.general_mertic}}</td>
		<td align="right">{{Transhipment.general_mertic}}</td>	

		<td align="right">{{Transhipment.general_mertic}}</td>
		<td align="right">{{Transhipment.general_mertic}}</td>

		<td align="right">{{THCList.general_mertic}}</td>

       </tr><tr >
        <td align="center">stevedore</td>
		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	

		<td align="right">{{THCList.stevedore}}</td>
		<td align="right">{{THCList.stevedore}}</td>	
	   
        <td align="right">{{Transhipment.stevedore}}</td>
		<td align="right">{{Transhipment.stevedore}}</td>	

		<td align="right">{{Transhipment.stevedore}}</td>
		<td align="right">{{Transhipment.stevedore}}</td>

		<td align="right">{{THCList.stevedore}}</td>

       </tr>
<tr >
        <td align="center">MUNTAJAT CARGO</td>
		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	

		<td align="right">{{THCList.muntajat}}</td>
		<td align="right">{{THCList.muntajat}}</td>	
	   
        <td align="right">{{Transhipment.muntajat}}</td>
		<td align="right">{{Transhipment.muntajat}}</td>	

		<td align="right">{{Transhipment.muntajat}}</td>
		<td align="right">{{Transhipment.muntajat}}</td>

		<td align="right">{{THCList.muntajat}}</td>

       </tr>

      </tbody>
     </table>   
    </div>
	
	</div><div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
  <input type="text" align="right" class="form-control input-sm text-right" ng-model="total  | number:3"  disabled>

		</div>
	</div> 
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
</div>
 <div class="col-sm-12 col-md-12 col-lg-12 ">
<table class="table table-striped table-hover dataTable no-footer">
<thead class="dataTables-Main-Head">
       <tr>
        <th class="text-left" colspan="1">Invoice No</th>
        <th class="text-right" colspan="1">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body" ng-repeat="charges in invList">
		<td align="left">{{charges.invoiceNo}}</td>
		<td align="right" class="form-control input-sm text-right">{{charges.bcAmount | number :3}}</td>
   </tbody>
</table>
</div>
         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Allocated Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="allAmount | number:3" disabled>
		</div>
	</div>

         	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b> Balance Amount</b></label>
		<div class="col-md-7 padding-left-0">

			<input type="text"  class="form-control input-sm text-right" ng-model="balAmount | number:3" disabled>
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
  
  