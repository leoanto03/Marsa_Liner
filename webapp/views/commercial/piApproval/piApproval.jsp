<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
  <form  name="hmApprovalForm"  >
   <div class="row" >
	<div class="col-md-12 padding-top-20 padding-bottom-20">
	<div class="col-md-4 "></div>
	  <div class="col-md-4 ">
	     <div class="form-group">
	      <div class="col-md-6">
	       <select class="form-control input-sm" data-ng-model="insuranceTypePIBean.selectedYear" ng-options="y for y in yearsListDrop"></select>
	      </div>
	      <div class="col-md-6">
	       <button class="btn btn-success btn-sm" ng-click="getPIApproval()" type="button">
	        <i class="fa fa-save"></i>
	        Submit
	       </button>
	       
	      </div>
	     </div>
	    </div>
	  </div>
	  </div>
   <div class="panel-body">
   <div class="row" >
  	<div class="table-responsive" >
        <table class="table table-striped table-bordered table-hover dataTable no-footer"  role="grid" style="width: 100%;">
         <thead>
          <tr role="row">
  			   <th rowspan=2 class="text-center">Club</th>
               <th rowspan=2 class="text-center">Vessel</th>
	           <th rowspan=2 class="text-center">GRT</th>
	           <th rowspan=2 class="text-center">Rate</th>
	           <th colspan=3 class="text-center">P & I -{{insuranceTypePIBean.selectedYear}}</th>
	           <th rowspan=2 class="text-center">Total P & I Premium </th>
	           <th rowspan=2 class="text-center">FD & D</th>
	           <th rowspan=2 class="text-center">Total P & I + FD & D</th>
	           <th colspan=5 class="text-center">P & I DEDUCTIBLES</th> 
	           <!-- <th rowspan=2 class="text-center">FD & D</th> -->
	       </tr>
        
   		  <tr>
	   		   <th class="text-center">P & I Premium </th>
	           <th class="text-center">XS Loss Rate</th>
	           <th class="text-center">{{insuranceTypePIBean.selectedYear}} XS Loss Premium </th>
	           <th class="text-center">Collision Claims</th>
	           <th class="text-center">Fixed & Floating Objects</th>
	           <th class="text-center">Cargo Claims</th>
	           <th class="text-center">Crew Claims</th>
	           <th class="text-center">All other Claims</th>
          </tr>
  		</thead>

  		<tbody>
  		<tr data-ng-repeat="piApprovalObj in displayedCollection">
  		<td>{{piApprovalObj.clubCode}}</td>
  		<td>{{piApprovalObj.vesselName}}</td>
  		<td class="text-right">{{piApprovalObj.grt}}</td>
  		<td class="text-right">{{piApprovalObj.rate | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.pniPremium | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.adjustment | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.xsLoss | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.pniPremium + piApprovalObj.xsLoss | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.fdndPremium | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.pniPremium + piApprovalObj.xsLoss+piApprovalObj.fdndPremium | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.collisionClaims | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.fixednfloatingObjects | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.cargoClaims | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.crewClaims | number:2}}</td>
  		<td class="text-right">{{piApprovalObj.allOtherClaims | number:2}}</td>
  		</tr>
  		<tr>  		
         <td></td>
  		<td colspan=3 align="center"><strong>Total</strong></td>
  		<td class="text-right"><strong>{{totPIPremium | number:2}}</strong></td>  		
  		 <td></td>
  		<td class="text-right"><strong>{{totAdjustment | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totalTotPIPremium | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totFDD | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totalPIFDD | number:2}}</strong></td>
  		</tr>
  		</tbody>
  	   </table>	
  	   </div>
  	   </div>
  	   
  	   
  	   <div class="row">
    <div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;P & I Invoices</div>
   </div>
   <div >
     <table class="table table-striped b-t b-light">
      <thead>
       <tr style="background-color: #eee;">
       <th class="text-center padding-both-side-2 width_2"></th>
        <th class="text-center padding-both-side-2 width_10">Vessel</th>
        <th class="text-center padding-both-side-2 width_10">Quarter</th>
        <th class="text-center padding-both-side-2 width_15">Due Date</th>
        <th class="text-center padding-both-side-2 width_10">Invoice No.</th>
        <th class="text-center padding-both-side-2 width_10">Cal. Amount</th>
        <th class="text-center width_10">Actual Amount</th>
        	<th class="width_5 text-center">Installment</th>
        <th class="text-center width_10">Remarks</th>
       </tr>
      </thead>
      
      <tbody>
      	<tr>
      		<td>
      			<label class="i-checks"> <input type="checkbox" id="isApprove" class="checkbox style-0" name="isApprove" ng-model="piDtl.isApprove" /> <i></i>
				</label>
      		</td>
      		<td class="text-center width_20">
      			<select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="piDtl.vesselName" ng-options="y for y in vesselNamelist"></select>
      			<!-- <selectivity list="vesselNamelist" data-ng-model="hmApprovalDtl.vesselName" id="vesselName" object="vesselName"></selectivity> -->
      		</td> 
      		<td class="text-center width_10">
      			<select class="form-control input-sm" id="quarter" name="quarter" data-ng-model="piDtl.quarter" ng-options="y for y in quarterlist"></select>      			
      		</td>
      		<td class="width_15">
		        <div class="col-xs-12">
		         <ng-bs3-datepicker data-ng-model="piDtl.dueDate" name="dueDate" friendly-name="Due Date" validation="required" />
		        </div>
		         <!-- <div class="input-group input-append date" id="subValidfromDate{{trIndex}}">
		          <input type="text" class="form-control input-sm" name="fromDate" id="fromDate{{trIndex}}" ng-model="hmDtl.dueDate" placeholder='dd/mm/yyyy' /> 
		          <span class="input-group-addon add-on"> <span           class="glyphicon glyphicon-calendar"></span>
		          </span>
		         </div> -->
        	</td>        
        	<td class="padding-both-side-2 width_10">
        		<input type="text" class=" form-control input-sm" name="invoiceNo" ng-model="piDtl.invoiceNo"  ">
        	</td>
          	<td class="text-center">{{piDtl.calcAmount/4 | number:2}}</td>
          	<td class="padding-both-side-2 width_10">
          		<input type="text" id="actualAmount{{trIndex}}" class="text-right form-control input-sm" ng-model="piDtl.actualAmount" placeholder="0.00"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"  ng-keyup="checkAMtVal(piDtl)"></td>
       		
														 <td>
						       		<selectivity list="instalment" property="piDtl.instalment"></selectivity>
						       </td> 
       		
       		<td class="width_10">
       			<textarea class="form-control input-sm" data-ng-model="piDtl.remarks"></textarea>
       		</td>
       	</tr>
      </tbody>
     </table>
     
    </div>
    
  	  </div>
  	     <div class="row" >
	<div class="col-md-12 padding-top-20 padding-bottom-20">
	<div class="col-md-4 "></div>
	  <div class="col-md-6 ">
	     <div class="form-group">
	      <div class="col-md-6">
	       <button class="btn btn-success btn-sm" ng-click="getPIApprove()" type="button">
	       <!--  <i class="fa fa-save"></i> -->
	        Save
	       </button>
	       <button ng-model="add" class="btn btn-success"  class="btn btn-success" ng-click="fileUpload()">
            <i class="fa fa-upload"></i> File Upload
           </button>
            <a id="tbPdfExport" stype="display:none" href="assets/docs/PI_SAMPLE.xlsx" download="PI_SAMPLE.xlsx"></a>
            <button class="btn btn-success" type="button"
								ng-click="approvedList()">
								  Confirmed Invoices
			</button>
	      </div>
	     </div>
	    </div>
	  </div>
	  </div>
         	</form>
</div>

<div class="panel panel-default panel-default-form ">
		<div class="panel-body">
	
	<div style="width: 100%; margin-left: 10%; margin-top: 3%">
						<div style="width: 80%" align="center">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
<!-- 										<th class="width_10">Id</th> -->
										<th class="width_15 text-center">Vessel Name</th>
										<th class="width_10 text-center">Installment</th>
										<th class="width_12 text-center">Date</th>
										<th class="width_8 text-center">Invoice No</th>
										<th class="width_5 text-center">Actual Amount</th>
										<!-- <th class="text-center width_10">PIN NO</th> -->
										<th class="text-center width_10">Remarks</th>
										<th class="text-center width_10">Invoice Type</th>
										<th class="text-center width_10">Actions</th>
										
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
						 		
									<tr ng-repeat="objItem in PiApprovedDetailList">
<!-- 								<td class="width_1">{{objItem.id}}</td> -->
								<td class="">{{objItem.vesselName}}</td>
								<td class="">{{objItem.quarter}}</td>
								<td class="width_22">
									<div class="col-xs-14">
										<ng-bs3-datepicker data-ng-model="objItem.dueDate"
											name="dueDate" friendly-name="Due Date" validation="required" />
									</div>

								</td>
								<td class="width_20"><input type="text"
									class="form-control input-sm" name="invoiceNo"
									ng-model="objItem.invoiceNo"
									 ></td>
									
								 	<td class="width_13"><input type="text"
									class="form-control input-sm" name="actualAmount"
									ng-model="objItem.actualAmount"
									ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"></td>
									
								 <!-- <td class="">{{objItem.purchaseInvNO}}</td> -->
								
									<td class="width_20"><input type="text"
									class="form-control input-sm" name="remarks"
									ng-model="objItem.remarks"
									 ></td>
										<td class="">{{objItem.type}}</td>
								 <td class="td-actions text-center width_13 text-nowrap">
								    <span style="display: inline-block; margin: 2px;">
							        <i class="fa  fa-pencil text-success text input-sm" data-ng-click="updateRow(objItem)" title="Update"></i>
							       </span>
							   	<span title="Approve"  class="edit-button  padding-right-5 ng-scope" data-ng-click="AprrovePi(objItem)">
		      				   		<i class="fa  fa-check-circle text-dark text"></i>
		        				</span>
		        				<span title="send Mail" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="sendMail(objItem)" >
		      				   		<i class="fa  fa-inbox text-dark text"></i>
		        				</span>
		        				 
							 </td>
							</tr>
								</tbody>
							</table>
						</div>
					</div>
	
	
	</div>
	</div>
</div>

<script type="text/ng-template" id="fileUpload">
 <div class="modal-header"> File Upload</div>
  <div class="row">
   <div class="col-lg-12">
    <div class="col-lg-12">
     <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)"  accept=".xls,.xlsx,.xlsm" />
    </div>
   </div> 
  </div>
  <div class="modal-footer">
<a ng-click="downloadFile()">Download sample file </a>
   <button class="btn btn-info" type="button" ng-click="fileupload()">Upload</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  </div>
 </script>
 
