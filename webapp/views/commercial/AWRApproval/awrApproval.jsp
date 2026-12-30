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
	       <select class="form-control input-sm" data-ng-model="awrApproval.selectedYear" ng-options="y for y in yearsListDrop"></select>
	      </div>
	      <div class="col-md-6">
	       <button class="btn btn-success btn-sm" ng-click="getawrp()" type="button">
	        <i class="fa fa-save"></i>
	        View
	       </button>
	         <button class="btn btn-success btn-sm" ng-click="exportExcel()" type="button">
	        <i class="fa fa-save"></i>
	        Excel Export
	       </button>
	       
	       <div class="excel"></div>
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
  			   <th  class="text-center">Period</th>
               <th  class="text-center">Vessel</th>
               <th  class="text-center">Port</th>
	           <th  class="text-center">Rotation</th>
	           <th  class="text-center">Allocation Type</th>
	           <th class="text-center">Count</th>
	           <th  class="text-center">Premium Amount</th>
	          
	       </tr>        
   		  
  		</thead>
  		<tbody>
  		<tr data-ng-repeat="awrpApprovalObj in awrApproval.awrApprovalList">
  		<td >{{awrpApprovalObj.fromDate}} <span class="text-center">to</span> {{awrpApprovalObj.toDate}}</td>
  		<td >{{awrpApprovalObj.vesselName}}</td>
  		<td >{{awrpApprovalObj.port}}</td>
  		Purchase
  		<td class="text-right">{{awrpApprovalObj.rotation}}</td>
  		<td class="text-right">
          <span ng-if="awrpApprovalObj.allocType=='PD'">Per Day</span>
          <span ng-if="awrpApprovalObj.allocType=='PM'">Per Month</span>
          <span ng-if="awrpApprovalObj.allocType=='PV'">Per Voyage</span>
          <span ng-if="awrpApprovalObj.allocType=='PR'">Per Rotation</span>
          <span ng-if="awrpApprovalObj.allocType=='PR'">Per Year</span>
        </td>
  		<td class="text-right">{{awrpApprovalObj.count}}</td>
  		<td class="text-right">{{awrpApprovalObj.premiumValue | number:2}}</td>
  		</tr>
  		<tr>
  		<td colspan=2 align="right"></td>
  		<td class="text-right"></td>
  		<td class="text-right"><strong>Total</strong></td>
  		<td colspan=4 class="text-right"><strong>{{totPremValue | number:2}}</strong></td>
  		</tr>
  		</tbody>
  		
  	   </table>	
  	   </div>
  	   </div>
  	  </div>
     
   
    
<!--      <div class="row">
    <div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;War Risk Invoices</div>
   </div>
   
   
   <div >
     <table class="table table-striped b-t b-light">
      <thead>
       <tr style="background-color: #eee;">
        <th class="text-center padding-both-side-2 width_10">Vessel</th>
        <th class="text-center padding-both-side-2 width_10">Quarter</th>
        <th class="text-center padding-both-side-2 width_15">Due Date</th>
        <th class="text-center padding-both-side-2 width_10">Invoice No.</th>
        <th class="text-center padding-both-side-2 width_10">Cal. Amount</th>
        <th class="text-center width_10">Actual Amount</th>
        <th class="text-center width_15">Remarks</th>
       </tr>
      </thead>
      <tbody ng-repeat="(trIndex, row) in awrApprovalDtl.hmWarRiskList">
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
      </tbody>
     </table>
     
    </div> -->
    
    
         <div class="row">
    <div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;War Risk Invoices</div>
   </div>
   
   
   <div>
		<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_1" style="border: 0px solid Red"><label
											class="i-checks m-b-none"> Select
										</label>
										<th class="width_17 text-center">Vessel Name</th>
										<th class="width_13 text-center">Voyage</th>
										<th class="width_20 text-center">Port</th>
										<th class="width_10 text-center">Quarter</th>
										<th class="width_15 text-center">Due Date</th>
										<th class="width_10 text-center">Invoice No</th>
										<th class="width_10 text-center">Calc. Amount</th>
										<th class="width_10 text-center">Actual Amount</th>
										<th class="text-center width_20">Remarks</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
								
								
								<tr>
										<td class="width_1">
      										<label class="i-checks m-b-none"><input type="checkbox" ng-model="awrApprovalDtl.select"><i></i></label>
										</td>
										<td class="width_17">
											<select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="awrApprovalDtl.vesselName" ng-options="y for y in vesselNamelist"></select>
										</td>
										<td class="width_13">
											<select class="form-control input-sm" id="voyagel" name="voyagel" data-ng-model="awrApprovalDtl.voyagel" ng-options="y for y in voyageIdlist"></select>
										</td>
										<td class="width_20">											
											<!-- <select class="form-control input-sm" id="port" name="port" data-ng-model="awrApprovalDtl.port" ng-options="y for y in portlist"></select>
											 -->
										<ui-select multiple ng-model="awrApprovalDtl.port" ng-disabled="disabled" close-on-select="false" sortable="true" appendToBody="true">
	         	 						<ui-select-match placeholder="">{{$item.fromPortl}}</ui-select-match>
									    <ui-select-choices repeat="port.id as port in portlist | propsFilter: {id: $select.search,text: $select.search, fromPortl: $select.search} | limitTo: display_limit" buffered-scroll="increaseLimit();">
									      <div class="col-md-12 col-sm-12 col-lg-12 pt-lr-0">
									      	<!-- <div class="col-md-2 pull-left pt-lr-1" ng-bind-html="port.voyagel | highlight: $select.search"></div> -->
									      	<div class="col-md-2 pull-left pt-lr-1" style="padding:10px;" ng-bind-html="port.portSeql | highlight: $select.search"></div>
									      	<div class="col-md-2 pull-left pt-lr-1" style="padding:10px;" ng-bind-html="port.fromPortl | highlight: $select.search"></div>
									      	<div class="col-md-4 pull-left pt-lr-1" style="padding:10px;" ng-bind-html="port.arrivlDtl | highlight: $select.search"></div>
									      	<div class="col-md-4  pull-left pt-lr-1" style="padding:10px;" ng-bind-html="port.depaDtl | highlight: $select.search"></div>
									      </div>
										</ui-select-choices>
										    <div></div>
									  </ui-select>
										</td>
										<td class="text-center width_15">
							      			<selectivity id="quarter" name="quarter" list="periodList" property="awrApprovalDtl.quarter"></selectivity>      			
							      		</td>
										<td class="width_15">
											<ng-bs3-datepicker data-ng-model="awrApprovalDtl.dueDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required" />
										</td>
										<td class="width_10">
											<input type="text" ng-model="awrApprovalDtl.invoiceNo" class="form-control">
										</td>
										<td class="width_10">{{(awrApprovalDtl.premiumValue/4) | number : 2}}</td>
										<td class="width_10">
												<input type="text"	ng-model="awrApprovalDtl.amount" class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" ng-keyup="checkAMtVal(awrApprovalDtl)">
										</td>
										<td class="width_20">
											<textarea class="form-control input-sm" data-ng-model="awrApprovalDtl.remarks"></textarea>
										</td>
									</tr>									
								</tbody>
							</table>
     
    </div>
    
    
         <div class="row">
          <div class="col-md-12 text-center">
           <button ng-model="add" class="btn btn-success" ng-if="!isEdit" class="btn btn-success" ng-click="saveHm()">
            <i class="fa fa-save"></i> Save
           </button>
          </div>
         </div>
         
         
         
         
         
         <div class="panel panel-default panel-default-form ">
		<div class="panel-body">
	
	<div style="width: 100%; margin-left: 5%; margin-top: 3%">
						<div style="width: 90%" align="center">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_5">Id</th>
										<th class="width_10">Purchase Invoice No</th>
										<th class="width_10 text-center">Vessel Name</th>
										<th class="width_10 text-center">Voyage</th>
										<th class="width_10 text-center">Port</th>
										<th class="width_10 text-center">Date</th>
										<th class="width_5 text-center">Quarter</th>
										<th class="width_5 text-center">Invoice No</th>
										<th class="width_5 text-center">Actual Amount</th>
										<th class="text-center width_10">Remarks</th>
										<th class="text-center width_5">Actions</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
								
								
									<tr ng-repeat="objItem in awrApproval.awrpDetailList1">
									<td class="width_1">{{objItem.awrpDtlId}}</td>
										<td class="width_10">{{objItem.pInvoiceNo}}</td>
										<td class="width_10">{{objItem.vesselName}}</td>
										<td class="width_10">{{objItem.voyagel}}</td>
										<td class="width_10">{{objItem.port}}</td>
										<td class="width_10">
											<ng-bs3-datepicker data-ng-model="objItem.dueDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required" />
										</td>
											<td class="">{{objItem.quarter}}</td>
										<td class="">
											<input type="text"	ng-model="objItem.invoiceNo" class="form-control">
										</td>
										<td class="">
											<input type="text"	ng-model="objItem.amount" class="form-control" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$">
										</td>
										<td class="">
											<textarea class="form-control input-sm" data-ng-model="objItem.remarks"></textarea>
										</td>
										 <td class="td-actions text-center width_5 text-nowrap">
								    		<span style="display: inline-block; margin: 2px;">
							        			<i class="fa  fa-pencil text-success text input-sm" data-ng-click="updateRow(objItem)" title="Update"></i>
							       			</span>
							   				<span title="Approve"  class="edit-button  padding-right-5 ng-scope" data-ng-click="AprrovePi(objItem)">
		      				   					<i class="fa  fa-check-circle text-dark text"></i>
		        							</span>
		        							<!-- <span title="send Mail" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="sendMail(objItem)" >
		      				   					<i class="fa  fa-inbox text-dark text"></i>
		        							</span>	 -->	   							
		        											 
							 			</td>
									</tr>
								</tbody>
							</table>
						</div>
					</div>
	
	
	</div>
	</div>
	
    
    
    
    
    
<!--      	<div class="row">
          <div class="col-md-12 text-center">
           <button ng-model="add" class="btn btn-success" ng-if="!isEdit" class="btn btn-success" ng-click="approveHm()">
            <i class="fa fa-save"></i> Approve
           </button>
          </div>
         </div> -->
         
         <div class="row">
          <div class="col-md-12 text-center">
           <button  ng-model="" class="btn btn-success btn-m" ng-click="export(awrApproval)">
            Export Excel 
           </button>
          </div>
         </div>
         	</form>
</div>
</div>
</div>