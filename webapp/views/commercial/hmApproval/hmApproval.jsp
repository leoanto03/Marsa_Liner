<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
 <div class="panel-body">
  <form  name="hmApprovalForm"  >
   <div class="row" >
	<div class="col-md-12 padding-top-20 padding-bottom-20">
	<div class="col-md-4 "></div>
	  <div class="col-md-4 ">
	     <div class="form-group">
	      <div class="col-md-6">
	       <select class="form-control input-sm" data-ng-model="hmApprovalDtl.selectedYear" ng-options="y for y in yearsListDrop"></select>
	      </div>
	      <div class="col-md-6">
	       <button class="btn btn-success btn-sm" ng-click="getHMApproval()" type="button">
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
  			   <th rowspan=2 class="text-center">Period</th>
               <th rowspan=2 class="text-center">Vessel</th>
	           <th rowspan=2 class="text-center">Value</th>
	           <th rowspan=2 class="text-center">Increased Value</th>
	           <th colspan=3 class="text-center">Rate</th>
	           <th colspan=2 class="text-center">Premium</th>
	           <th rowspan=2 class="text-center">0.5% Issuance Fee</th>
	           <th rowspan=2 class="text-center">Total Premium (H&M + IV) +  .5% Issuance Fee</th>
	           <th colspan=3 class="text-center">Premium</th>
	           <th rowspan=2 class="text-center">GRAND TOTAL</th>
	           <th rowspan=2 class="text-center">Deductibles (CL 12)</th> 
	           <th rowspan=2 class="text-center">MDAD</th> 
	       </tr>
        
   		  <tr>
	   		   <th class="text-center">Value</th>
	           <th class="text-center">IV</th>
	           <th class="text-center">W/Risk</th>
	           <th class="text-center">Value</th>
	           <th class="text-center">IV</th>
	           <th class="text-center">War Risk</th>
	           <th class="text-center">0.5% Issuance Fee</th>
	           <th class="text-center">Total (War)</th>
          </tr>
  		</thead>
  		<tbody>
  		<tr data-ng-repeat="hmApprovalObj in hmApprovalDtl.hmApprovalList">
  		<td >{{hmApprovalObj.fromDate}} <span class="text-center">to</span> {{hmApprovalObj.toDate}}</td>
  		<td >{{hmApprovalObj.vesselName}}</td>
  		<td class="text-right">{{hmApprovalObj.values | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.increasedValue | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.rateValue | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.rateIncreasedValue | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.rateWarRisk | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.premiumValue | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.premiumIncreasedValue | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.issuanceFee | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.totalIssuance | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.premiumWarRisk | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.warIssuance | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.totalWar | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.totalIssuance + hmApprovalObj.totalWar | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.deductibles | number:2}}</td>
  		<td class="text-right">{{hmApprovalObj.mdad | number:2}}</td>
  		</tr>
  		<tr>
  		<td colspan=2 align="right"><strong>Total</strong></td>
  		<td class="text-right"><strong>{{totalValue | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totalIncValue | number:2}}</strong></td>
  		<td colspan=4 class="text-right"><strong>{{totPremValue | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totPremIValue | number:2}}</strong></td>
  		<td class="text-right"> <strong>{{totIssuanceFee | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totPreIssuanceFee | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totPremWarRisk | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totPremIssuWarRisk | number:2}}</strong></td>
  		<td class="text-right"><strong>{{totWar  | number:2}}</strong></td>
  		<td class="text-right"><strong>{{grandTot | number:2}}</strong></td>
  		</tr>
  		</tbody>
  		
  	   </table>	
  	   </div>
  	   </div>
  	  </div>
     <div class="row">
    <div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;H&M + IV invoices</div>
   </div>
   <div >
     <table class="table table-striped b-t b-light">
      <thead>
       <tr style="background-color: #eee;">
       <th class="text-center padding-both-side-2 width_2"></th>
        <th class="text-center padding-both-side-2 width_20">Vessel</th>
        <th class="text-center padding-both-side-2 width_10">Quarter</th>
        <th class="text-center padding-both-side-2 width_15">Due Date</th>
        <th class="text-center padding-both-side-2 width_10">Invoice No.</th>
        <th class="text-center padding-both-side-2 width_10">Cal. Amount</th>
        <th class="text-center width_10">Actual Amount</th>
        <th class="text-center width_10">Remarks</th>
       </tr>
      </thead>
      <tbody>
      	<tr>
      		<td>
      			<label class="i-checks"> <input type="checkbox" id="isApprove" class="checkbox style-0" name="isApprove" ng-model="hmDtl.isApprove" /> <i></i>
				</label>
      		</td>
      		<td class="text-center width_20">
      			<select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="hmDtl.vesselName" ng-options="y for y in vesselNamelist"></select>
      			<!-- <selectivity list="vesselNamelist" data-ng-model="hmApprovalDtl.vesselName" id="vesselName" object="vesselName"></selectivity> -->
      		</td>
      		<td class="text-center width_10">
      			<select class="form-control input-sm" id="quarter" name="quarter" data-ng-model="hmDtl.quarter" ng-options="y for y in quarterlist"></select>      			
      		</td>
      		<td class="width_10">
		        <div class="col-xs-12">
		         <ng-bs3-datepicker data-ng-model="hmDtl.dueDate" name="dueDate" friendly-name="Due Date" validation="required" />
		        </div>
		         <!-- <div class="input-group input-append date" id="subValidfromDate{{trIndex}}">
		          <input type="text" class="form-control input-sm" name="fromDate" id="fromDate{{trIndex}}" ng-model="hmDtl.dueDate" placeholder='dd/mm/yyyy' /> 
		          <span class="input-group-addon add-on"> <span           class="glyphicon glyphicon-calendar"></span>
		          </span>
		         </div> -->
        	</td>        
        	<td class="padding-both-side-2 width_10">
        		<input type="text" class=" form-control input-sm" name="invoiceNo" ng-model="hmDtl.invoiceNo" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$">
        	</td>
          	<td class="text-center">{{hmDtl.calcAmount/4 | number:2}}</td>
          	<td class="padding-both-side-2 width_10">
          		<input type="text" id="actualAmount{{trIndex}}" class="text-right form-control input-sm" ng-model="hmDtl.actualAmount" placeholder="0.00"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" ng-keyup="checkAMtVal(hmDtl,'HM')"></td>
       		<td class="width_10">
       			<textarea class="form-control input-sm" data-ng-model="hmDtl.remarks"></textarea>
       		</td>
       	</tr>
      </tbody>
      <!-- <tbody ng-repeat="(trIndex, row) in hmApprovalDtl.hmIVList">
       <tr>
    <td class="text-center width_10" rowspan="4" ng-if="trIndex==0">{{vesselName}}</td>
      <td class="text-center width_10" rowspan="4" ng-if="trIndex>0"></td>
      <td class="text-center">{{row.quarter}}</td>
        <td class="width_15">

        <div class="col-xs-12">
         <ng-bs3-datepicker data-ng-model="row.dueDate" name="dueDate" friendly-name="Due Date" validation="required" />
        </div>
         <div class="input-group input-append date"
          id="subValidfromDate{{trIndex}}">
          <input type="text" class="form-control input-sm"
           name="fromDate" id="fromDate{{trIndex}}"
           ng-model="row.fromDate" placeholder='dd/mm/yyyy' /> <span
           class="input-group-addon add-on"> <span
           class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </td>
        
        <td class="padding-both-side-2 width_10"><input type="text"
         class=" form-control input-sm"
         name="invoiceNo" ng-model="row.invoiceNo"
           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"></td>
          <td class="text-center">{{row.calcAmount | number:2}}</td>
          
     
        <td class="padding-both-side-2 width_10"><input type="text" id="actualAmount{{trIndex}}"
         class="text-right form-control input-sm" ng-model="row.actualAmount"
         placeholder="0.00"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"></td>
       <td class="width_10"><textarea class="form-control input-sm" data-ng-model="row.remarks"></textarea></td>


       </tr>
      </tbody> -->
     </table>
     
    </div>
    
     <div class="row">
    <div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;War Risk Invoices</div>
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
        <th class="text-center width_10">Remarks</th>
       </tr>
      </thead>
      
      <tbody>
      	<tr>
      		<td>
      			<label class="i-checks"> <input type="checkbox" id="isApprove" class="checkbox style-0" name="isApprove" ng-model="hmDtl1.isApprove" /> <i></i>
				</label>
      		</td>
      		<td class="text-center width_20">
      			<select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="hmDtl1.vesselName" ng-options="y for y in vesselNamelist"></select>
      			<!-- <selectivity list="vesselNamelist" data-ng-model="hmApprovalDtl.vesselName" id="vesselName" object="vesselName"></selectivity> -->
      		</td> 
      		<td class="text-center width_10">
      			<select class="form-control input-sm" id="quarter" name="quarter" data-ng-model="hmDtl1.quarter" ng-options="y for y in quarterlist"></select>      			
      		</td>
      		<td class="width_15">
		        <div class="col-xs-12">
		         <ng-bs3-datepicker data-ng-model="hmDtl1.dueDate" name="dueDate" friendly-name="Due Date" validation="required" />
		        </div>
		         <!-- <div class="input-group input-append date" id="subValidfromDate{{trIndex}}">
		          <input type="text" class="form-control input-sm" name="fromDate" id="fromDate{{trIndex}}" ng-model="hmDtl.dueDate" placeholder='dd/mm/yyyy' /> 
		          <span class="input-group-addon add-on"> <span           class="glyphicon glyphicon-calendar"></span>
		          </span>
		         </div> -->
        	</td>        
        	<td class="padding-both-side-2 width_10">
        		<input type="text" class=" form-control input-sm" name="invoiceNo" ng-model="hmDtl1.invoiceNo" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$">
        	</td>
          	<td class="text-center">{{hmDtl1.calcAmount/4 | number:2}}</td>
          	<td class="padding-both-side-2 width_10">
          		<input type="text" id="actualAmount{{trIndex}}" class="text-right form-control input-sm" ng-model="hmDtl1.actualAmount" placeholder="0.00"  ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" ng-keyup="checkAMtVal(hmDtl1,'WAR')"></td>
       		<td class="width_10">
       			<textarea class="form-control input-sm" data-ng-model="hmDtl1.remarks"></textarea>
       		</td>
       	</tr>
      </tbody>
      
      
      <!-- <tbody ng-repeat="(trIndex, row) in hmApprovalDtl.hmWarRiskList">
       <tr>
     <td class="text-center width_10" rowspan="4" ng-if="trIndex==0">{{vesselName}}</td>
      <td class="text-center width_10" rowspan="4" ng-if="trIndex>0"></td>
      <td class="text-center">{{row.quarter}}</td>
        <td class="width_15">

        <div class="col-xs-12">
         <ng-bs3-datepicker data-ng-model="row.dueDate" name="dueDate" friendly-name="Due Date" validation="required" />
        </div>
         <div class="input-group input-append date"
          id="subValidfromDate{{trIndex}}">
          <input type="text" class="form-control input-sm"
           name="fromDate" id="fromDate{{trIndex}}"
           ng-model="row.fromDate" placeholder='dd/mm/yyyy' /> <span
           class="input-group-addon add-on"> <span
           class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </td>
        
        <td class="padding-both-side-2 width_10"><input type="text"
         class=" form-control input-sm"
         name="invoiceNo" ng-model="row.invoiceNo"
          ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"></td>
          <td class="text-center">{{row.calcAmount | number:2}}</td>
          
     
        <td class="padding-both-side-2 width_10"><input type="text" id="actualAmount{{trIndex}}"
         class="text-right form-control input-sm" ng-model="row.actualAmount"
         placeholder="0.00" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"></td>
       <td class="width_10"><textarea class="form-control input-sm" data-ng-model="row.remarks"></textarea></td>


       </tr>
      </tbody> -->
     </table>
     
    </div>
    
    
    
    
     <div class="row">
          <div class="col-md-12 text-center">
           <button ng-model="add" class="btn btn-success" ng-if="!isEdit" class="btn btn-success" ng-click="approveHm()">
            <i class="fa fa-save"></i> Save
           </button>
           <button ng-model="add" class="btn btn-success" ng-if="!isEdit" class="btn btn-success" ng-click="fileUpload()">
            <i class="fa fa-upload"></i> File Upload
           </button>
                 <a id="tbPdfExport" stype="display:none" href="assets/docs/HM_SAMPLE.xlsx" download="HM_SAMPLE.xlsx"></a> 
           
          </div>
         </div>
         	</form>
         
         	
</div>
</div>

  	
         <div class="panel panel-default panel-default-form">
 	<div class="panel-body">
    <div class="row">
   		<div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;H&M + IV invoices</div>
   	</div>
   	<div>
     <table class="table table-striped b-t b-light">
      <thead>
       <tr style="background-color: #eee;">
       <th class="text-center padding-both-side-2 width_5">Id</th>
       <th class="text-center padding-both-side-2 width_8">Purchase Invoice No</th>
        <th class="text-center padding-both-side-2 width_10">Vessel</th>
        <th class="text-center padding-both-side-2 width_10">Quarter</th>
        <th class="text-center padding-both-side-2 width_7">Due Date</th>
        <th class="text-center padding-both-side-2 width_16">Invoice No.</th>
        <th class="text-center padding-both-side-2 width_10">Cal. Amount</th>
        <th class="text-center width_10">Actual Amount</th>
        <th class="text-center width_18">Remarks</th>
        <th class="text-center width_10">Actions</th>
       </tr>
      </thead>
      <tbody ng-repeat="row in approvedhmIVList">
      	<tr>
      	<td>{{row.id}}</td>
      		<td>{{row.purchaseInvNO}}</td>
      		<td class="text-center">{{row.vesselName}}</td> 
      		<td class="text-center">{{row.quarter}}</td>
      		<!-- <td class="text-center">
		        <div class="col-xs-12">{{row.dueDate}}</div>
        	</td>  -->     
        	<td class="width_15">
				<div class="col-xs-12">
					<ng-bs3-datepicker data-ng-model="row.dueDate"
						name="dueDate" friendly-name="Due Date" validation="required" />
				</div>
			</td>  
			<td  ><input type="text"	class="form-control input-sm" name="invoiceNo"	ng-model="row.invoiceNo"></td>
			<td  ><input type="text"	class="form-control input-sm" name="calcAmount"	ng-model="row.calcAmount"></td>
			<td  ><input type="text"	class="form-control input-sm" name="actualAmount" ng-model="row.actualAmount"></td>
			<td  ><input type="text"	class="form-control input-sm" name="remarks" ng-model="row.remarks"></td>
									
        <!-- 	<td class="text-center padding-both-side-2">{{row.invoiceNo}}</td>
          	<td class="text-center">{{row.calcAmount | number:2}}</td>
          	<td class="padding-both-side-2">{{row.actualAmount}}</td>
       		<td class="">{{row.remarks}}</td> -->
       		 <td class="td-actions text-center width_13 text-nowrap">
								    <span style="display: inline-block; margin: 2px;">
							        <i class="fa  fa-pencil text-success text input-sm" data-ng-click="updateRow(row)" title="Update"></i>
							       </span>
							   	<span title="Approve"  class="edit-button  padding-right-5 ng-scope" data-ng-click="Aprroverow(row)">
		      				   		<i class="fa  fa-check-circle text-dark text"></i>
		        				</span>
		        				<span title="send Mail" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="sendMail(row)" >
		      				   		<i class="fa  fa-inbox text-dark text"></i>
		        				</span>
		        				 
							 </td>
       	</tr>
      </tbody>
     </table>
    </div>
    
    
    <div class="row">
    	<div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;War Risk Invoices</div>
   	</div>
   	<div>
     <table class="table table-striped b-t b-light">
      <thead>
       <tr style="background-color: #eee;">
        <th class="text-center padding-both-side-2 width_5">Id</th>
       <th class="text-center padding-both-side-2 width_8">Purchase Invoice No</th>
        <th class="text-center padding-both-side-2 width_10">Vessel</th>
        <th class="text-center padding-both-side-2 width_10">Quarter</th>
        <th class="text-center padding-both-side-2 width_7">Due Date</th>
        <th class="text-center padding-both-side-2 width_16">Invoice No.</th>
        <th class="text-center padding-both-side-2 width_10">Cal. Amount</th>
        <th class="text-center width_10">Actual Amount</th>
        <th class="text-center width_18">Remarks</th>
        <th class="text-center width_10">Actions</th>
       </tr>
      </thead>      
      <tbody ng-repeat="row in approvedhmWarRiskList">
      	<tr>
      	<td>{{row.id}}</td>
      		<td>{{row.purchaseInvNO}}</td>
      		<td class="text-center">{{row.vesselName}}</td> 
      		<td class="text-center">{{row.quarter}}</td>
      		<!-- <td class="text-center">
		        <div class="col-xs-12">{{row.dueDate}}</div>
        	</td>        
        	<td class="text-center padding-both-side-2">{{row.invoiceNo}}</td>
          	<td class="text-center">{{row.calcAmount | number:2}}</td>
          	<td class="padding-both-side-2">{{row.actualAmount}}</td>
       		<td class="">{{row.remarks}}</td> -->
       		<td class="width_15">
				<div class="col-xs-12">
					<ng-bs3-datepicker data-ng-model="row.dueDate"
						name="dueDate" friendly-name="Due Date" validation="required" />
				</div>
			</td>  
			<td ><input type="text"	class="form-control input-sm" name="invoiceNo"	ng-model="row.invoiceNo"></td>
			<td ><input type="text"	class="form-control input-sm" name="calcAmount"	ng-model="row.calcAmount"></td>
			<td ><input type="text"	class="form-control input-sm" name="actualAmount" ng-model="row.actualAmount"></td>
			<td  ><input type="text"	class="form-control input-sm" name="remarks" ng-model="row.remarks"></td>
						
       		 <td class="td-actions text-center width_13 text-nowrap">
								    <span style="display: inline-block; margin: 2px;">
							        <i class="fa  fa-pencil text-success text input-sm" data-ng-click="updateRow(row)" title="Update"></i>
							       </span>
							   	<span title="Approve"  class="edit-button  padding-right-5 ng-scope" data-ng-click="AprroveWarRisk(row)">
		      				   		<i class="fa  fa-check-circle text-dark text"></i>
		        				</span>
		        				<span title="send Mail" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="sendMail(row)" >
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