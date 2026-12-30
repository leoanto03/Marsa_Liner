<style>
 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 


 { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
.form-label-control{
line-height: 35px;
}
</style>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Finance</a>
    </li>
    <li>
     <a>Transaction</a>
    </li>
    <li>
     <a x-ui-sref="app.finance.transaction.journalvoucher.list">Journal Voucher</a>
    </li>
    <li ng-if="journalVoucher.isEdit">
     <a x-ui-sref="app.finance.transaction.journalvoucher.edit">View</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" name="journalVoucherForm" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
     <fieldset ng-disabled="viewDisable">
     	<div class="col-sm-4 col-md-4 col-lg-4" ng-if="viewJv">
	 		<div class="form-group">
	       		<label for="inputPassword" class="control-label col-md-6 bold">JV Number</label>
	       		<div class="col-md-6">
	       			<label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.jvNumber"></label>
	       		</div>
	      	</div>
	    </div>
	    
	    <div class="col-sm-4 col-md-4 col-lg-4" ng-if="!viewJv">
	 		<div class="form-group">
	       		<label for="inputPassword" class="control-label col-md-6 bold">JV Number</label>
	       		<div class="col-md-6">
	       			<label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.jvNumber"></label>
	       		</div>
	      	</div>
	    </div>
	    
	    <div class="col-sm-4 col-msd-4 col-lg-4">
	    	<div class="form-group">
	        	<label for="inputPassword" class="control-label col-md-6 bold">JV Date</label>
		        <div class="col-md-6">
		          <div class='input-group date datetimepick' >
	                  <input type="text" class="form-control" ng-model="journalVoucher.dataOfIssue" 
	                  placeholder="dd/mm/yyyy" id="dataOfIssue" 
	                     value="{{journalVoucher.dataOfIssue}}" name="dataOfIssue" ng-disabled="true" />
	                  
	              </div>
		        </div>
	       	</div>
	    </div>
	    <div class="col-sm-4 col-msd-4 col-lg-4">
	    	<div class="form-group">
		       	<label for="inputPassword" class="control-label col-md-6 col-lg-6 bold">Narration</label>
		       	<div class="col-md-6">
		        	<label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.narration"></label>
		       	</div>
	      	</div>
	    </div>
	    <div class="col-sm-4 col-md-4 col-lg-4">
	    	  <div class="form-group">
		      	<label for="inputPassword" class="control-label col-md-6 bold">Company</label>
		      	<div class="col-md-6">
		            <label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.company"></label>
		      	</div>
		     </div>
	    </div>
	    
	    <div class="col-sm-4 col-md-4 col-lg-4">
	    	  <div class="form-group">
		      	<label for="inputPassword" class="control-label col-md-6 bold">Exg. Rate Loss/Gain</label>
		      	<div class="col-md-6">
		            <label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.autoFlag"></label>
		      	</div>
		     </div>
	    </div>
	    
	    <div class="col-sm-4 col-md-4 col-lg-4" ng-if="journalVoucher.countcheck=='YES'">
	    <div class="form-group">
	    <label class="control-label col-md-6 bold">Attached	Files</label>
	    <div class="col-md-6" ng-repeat="($index,filelist) in journalVoucher.fileuploadlist">
	    <a id="tbnewExport{{$index}}" style="display: none"
			href="quotationfilePath/{{journalVoucher.jvNumber}}/{{filelist.filename}}"
				download="{{filelist.filename}}"></a> 
					{{$index+1}} ) <a href="quotationfilePath/{{journalVoucher.jvNumber}}/{{filelist.filename}}"
						download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
	    
	    </div>
	    </div>
	    </div>
	    <div class="col-sm-4 col-md-4 col-lg-4" ng-if="journalVoucher.rotation_number!='' && journalVoucher.load_rotation!=''">
	    	 <div class="form-group">
		      	<label for="inputPassword" class="control-label col-md-6 bold">Discharge Rotation</label>
		      	<div class="col-md-6">
		            <label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.rotation_number"></label>
		      	</div>
		     </div>
		      <div class="form-group">
		      	<label for="inputPassword" class="control-label col-md-6 bold">Load Rotation</label>
		      	<div class="col-md-6">
		            <label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.load_rotation"></label>
		      	</div>
		     </div>
								    
							
								</div>
	    <div class="col-sm-4 col-md-4 col-lg-4" ng-if="journalVoucher.countcheck=='NO'">
	    
	    <div class="form-group">
	    
	    <label class="control-label col-md-6 bold">File Upload </label>
	    <div class="col-md-6">
			<div class="input-group">
				<input type="file" class="form-control btn-primary" class="form-control input-sm" name="excelfile"
					onchange="angular.element(this).scope().uploadFile(this)" />
						<span class="input-group-btn ">
							<button class="btn btn-info input-sm" type="button"
								ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
									<i class="fa fa-plus"></i>
							</button>
						</span>
			</div>
		</div>
	    
	    <div class="col-md-7">
	    
	    <div class="" ng-repeat="(tIndex, filelist) in viewInvoiceHeader.files">
	    {{tIndex+1}} ) <a style="color:green"> {{filelist.filename}}</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<button class="btn btn-default input-sm" type="button"
				ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
					<i class="fa fa-trash" style="font-size:24px;color:red"></i>
			</button>
		</div>
		<button class="btn btn-success"type="button"  ng-click="upload(journalVoucher.jvNumber)"style="margin-left: 200px;"><i class="fa fa-save"></i> Upload</button>
	    
	    
	    </div>
	    
	    
	    
	    </div>
	    
	    </div>
	     <div class="col-sm-4 col-md-4 col-lg-4">
	    </div>
	        <div class="col-sm-4 col-md-4 col-lg-4">
	      <div class="form-group">
		      	<label for="inputPassword" class="control-label col-md-6 bold">JV Transaction Created Date</label>
		      	<div class="col-md-6">
		            <label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.createdt"></label>
		      	</div>
		     </div>
		     <div class="form-group">
		      	<label for="inputPassword" class="control-label col-md-6 bold">JV Posted Date</label>
		      	<div class="col-md-6">
		            <label for="inputPassword" class="form-label-control" ng-bind="journalVoucher.posteddate"></label>
		      	</div>
	    </div>
	       
	    </div>
	  </fieldset>
     </div> <!-- /col-sm-12 -->
   </div> <!-- /row -->
        
       <div class="table-responsive clear">
          <table class="table table-striped b-t b-light" st-table="row" st-safe-src="row">
	          <thead class="dataTables-Main-Head">
	          <tr>
			          <th class="width_1"></th>
			        <th class="sorting" st-sort="jvNumber">Account Head</th>
			          <th class="text-center width_5" st-sort="accountName">Sub Account Code</th>
			          <th class="text-center width_5" st-sort="subAccountName">Narration</th>
			          <th class="text-center width_5"st-sort="narration">Cur</th>
			          <th class="text-center width_5" st-sort="currency">Rate</th>
			          
			          <th class="text-center width_5" st-sort="tcDebitAmount">Local Debit(AED)</th>
			          <th class="text-center width_5" st-sort="bcDebitAmount">Local Credit(AED)</th>
			          
			          <th class="text-center width_5" st-sort="tcDebitAmount">TC Debit</th>
			          <th class="text-center width_5" st-sort="bcDebitAmount">BC Debit</th>
			          <th class="text-center width_5" st-sort="tcCreditAmount">TC Credit</th>
			          <th class= "text-center width_5" st-sort="bcCreditAmount">BC Credit</th> 
		          </tr> 
	          </thead> 
	          <tbody ng-repeat="(trIndex, row) in journalVoucher.tables" ng-controller="tableViewCtrl">	          
		          <tr>
		          	<td class="padding-both-side-2 width_1">
		            	<label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}" /><i></i></label>						
		            </td>
		            <td class="padding-both-side-2 width_5">
		            	<!-- <select class="form-control input-sm" id="txtAccountCode{{trIndex}}" ng-model="row.accountCode" ng-disabled="viewDisable" ng-options="acc.id as acc.text for acc in accountHeadList">
		             	</select> -->
		             	<input type="hidden" class="form-label-control" ng-model="row.accountCode" />	
		             	<label class="form-label-control" ng-bind="row.accountName"></label>		             	
		            </td>
		            <td>
<!-- 						<select class="form-control input-sm" id="txtSubAccountCode{{$index}}" ng-model="row.subAccountCode" ng-disabled="viewDisable" ng-options="subAcc.id as subAcc.text for subAcc in subAccountCodeList"> -->
<!-- 		             	</select>  -->
<label class="form-label-control" ng-bind="row.subAccountName"></label> 
		            </td>
		            <td class="padding-both-side-2 width_5">
		            	<label class="form-label-control" ng-bind="row.narration"></label>
		            </td>
		            <td class="padding-both-side-2 text-center width_5">
		             	<!-- <select class="form-control input-sm" ng-model="row.currency" ng-disabled="viewDisable" ng-options="cur.id as cur.text for cur in currencyList">
		             	</select> -->
		             	<label class="form-label-control" ng-bind="row.currency"></label>
		            </td>
		            <td class="padding-both-side-2 width_5" align="right">
		              <label class="form-label-control" ng-bind="row.exchangeRate "></label>
		            </td>
		            
		              <td class="padding-both-side-2 width_5" align="right">
		            	
		            	<label class="form-label-control" ng-bind="row.localDebitAmount  | number:2"></label>
		            </td>
		            <td class="padding-both-side-2 width_5" align="right">
		            	<label class="form-label-control" ng-bind="row.localCreditAmount  | number:2"></label>
		            </td>
		            
		            
		            <td class="padding-both-side-2 width_5" align="right">
		            	
		            	<label class="form-label-control" ng-bind="row.tcDebitAmount  | number:2"></label>
		            </td>
		            <td class="padding-both-side-2 width_5" align="right">
		            	<label class="form-label-control" ng-bind="row.bcDebitAmount  | number:2"></label>
		            </td>
		            <td class="padding-both-side-2 width_5" align="right">
		            	<label class="form-label-control" ng-bind="row.tcCreditAmount  | number:2"></label>
		            </td>
		            <td class="padding-both-side-2 width_5" align="right">
		            	<label class="form-label-control" ng-bind="row.bcCreditAmount  | number:2"></label>
		            </td>
		          </tr>
		          <!-- Attributes list -->
		          <tr>
		        	<td colspan="12">
			        	<div class="col-sm-12">
			        	<fieldset ng-disabled="">
			        	<div class="col-sm-2 padding-top-5" ng-if="row.isVoyage">
							<label class="col-md-5 control-label bold"> Voyage
								
							</label>
							<div class="col-md-7">
						              <!-- <select class="form-control input-sm" id="voyageCode{{trIndex}}" ng-model="row.voyageCode" ng-options="voy.id as voy.text for voy in voyageList">
								 	  </select> -->
								 	  <label class="form-label-control" ng-bind="row.voyageName"></label>
						     </div>
						</div>
			        	<div class="col-sm-2 padding-top-5" ng-if="row.isVessel">
							<label class="col-md-5 control-label bold"> Vessel
								
							</label>
							<div class="col-md-7">
						           <!-- <select class="form-control input-sm" id="vesselCode{{trIndex}}" ng-model="row.vesselCode" ng-options="ves.id as ves.text for ves in vesselList">
								   </select> -->
								    <label class="form-label-control" ng-bind="row.vesselName"></label>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isService">
							<label class="col-md-5 control-label"> Service
								
							</label>
							<div class="col-md-7">
						             <!-- <select class="form-control input-sm" id="sectorCode{{trIndex}}" ng-model="row.sectorCode" ng-options="sec.id as sec.text for sec in sectorList">
								 	 </select> -->
								 	   <label class="form-label-control" ng-bind="row.sectorName"></label>
						     </div>
						</div>
<!-- 						Shakthi added -->
						<div class="col-sm-2 padding-top-5" ng-if="row.isjvType">
							<label class="col-md-5 control-label"> Jv Type
								
							</label>
							<div class="col-md-7">
						             <!-- <select class="form-control input-sm" id="sectorCode{{trIndex}}" ng-model="row.sectorCode" ng-options="sec.id as sec.text for sec in sectorList">
								 	 </select> -->
								 	   <label class="form-label-control" ng-bind="row.jvTypeName"></label>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isEmployee">
							<label class="col-md-5 control-label"> Employee
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="employeeCode{{trIndex}}" ng-model="row.employeeCode" ng-options="emp.id as emp.text for emp in employeeList">
								   </select>
						     </div>
						</div>
						
						<div class="col-sm-3 padding-top-5" ng-if="row.isPort && row.portSequence ==null">
							<label class="col-md-5 control-label">  Port
								
							</label>
							<div class="col-md-7">
						  <label class="form-label-control" ng-bind="row.portSequence"> </label> 
								<label class="form-label-control" ng-bind="row.portCode"> </label>
<%-- 							${row.portCode} --%>
<!-- 						  <label class="form-label-control "></label> -->
<!-- 						   <select class="form-control input-sm" id="portCode{{trIndex}}" ng-model="row.portCode" ng-options="port.id as port.text for port in portList"> -->
<!-- 							 </select> -->
						     </div>
						</div>
						
						<div class="col-sm-3 padding-top-5" ng-if="row.isPort && row.portSequence != null">
							<label class="col-md-5 control-label">  Port Seq - Port
								
							</label>
							<div class="col-md-7">
						  <label class="form-label-control" ng-bind="row.portSequence"> </label> -
								<label class="form-label-control" ng-bind="row.portCode"> </label>
<%-- 							${row.portCode} --%>
<!-- 						  <label class="form-label-control "></label> -->
<!-- 						   <select class="form-control input-sm" id="portCode{{trIndex}}" ng-model="row.portCode" ng-options="port.id as port.text for port in portList"> -->
<!-- 							 </select> -->
						     </div>
						</div>
						
<!-- 						<div class="col-sm-2 padding-top-5" ng-if="row.isPortSequence"> -->
<!-- 							<label class="col-md-5 control-label"> Port.Seq -->
								
<!-- 							</label> -->
<!-- 							<div class="col-md-7"> -->
<!-- 						          <input type="text" class="form-control input-sm"  id="PortSequence{{trIndex}}" ng-model="row.portSequence" name="PortSequence"/> -->
<!-- 						     </div> -->
<!-- 						</div> -->
						
						<div class="col-sm-2 padding-top-5" ng-if="row.isDepartment">
							<label class="col-md-5 control-label"> Department
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="departmentCode{{trIndex}}" ng-model="row.departmentCode" ng-options="dep.id as dep.text for dep in departmentList">
								   </select>
						     </div>
						</div>
						
						<div class="col-sm-2 padding-top-5" ng-if="row.isAgent">
							<label class="col-md-5 control-label"> Agent
								
							</label>
							<div class="col-md-7">
						           <select class="form-control input-sm" id="agentCode{{trIndex}}" ng-model="row.agentCode" ng-options="agent.id as agent.text for agent in agentList">
								   </select>
						     </div>
						</div>
						
						<div class="col-sm-2 padding-top-5" ng-if="row.isLocation">
							<label class="col-md-5 control-label"> Location
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="countryCode{{trIndex}}" ng-model="row.countryCode" ng-options="country.id as country.text for country in countryList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isCustomer">
							<label class="col-md-5 control-label"> Customer
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="customerCode{{trIndex}}" ng-model="row.customerCode" ng-options="cus.id as cus.text for cus in customerList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isSupplier">
							<label class="col-md-5 control-label"> Supplier
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="supplierCode{{trIndex}}" ng-model="row.supplierCode" ng-options="sup.id as sup.text for sup in supplierList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isDesignation">
							<label class="col-md-5 control-label"> Designation
								
							</label>
							<div class="col-md-7">
						             <select class="form-control input-sm" id="designationCode{{trIndex}}" ng-model="row.designationCode" ng-options="desig.id as desig.text for desig in designationList">
								 	 </select>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isCostCenter">
							<label class="col-md-5 control-label"> CostCtr
								
							</label>
							<div class="col-md-7">
						             <input type="text" class="form-control input-sm"  id="CostCenter{{trIndex}}" ng-model="row.costCenter" name="CostCenter"/>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isCompany">
							<label class="col-md-5 control-label"> Company
								
							</label>
							<div class="col-md-7">
							
																						 	   <label class="form-label-control" ng-bind="row.companyCode"></label>
							
<!-- 						             <select class="form-control input-sm" id="companyCode{{trIndex}}" ng-model="row.companyCode" ng-options="company.id as company.text for company in companyList"> -->
<!-- 								 	 </select> -->
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityGO">
							<label class="col-md-5 control-label">Qty(MT)GO</label>
							<div class="col-md-7">
						             <input type="text" class="form-control input-sm"  id="QuantityGO{{trIndex}}" ng-model="row.quantityGO" name="QuantityGO"/>
						     </div>
						</div>
						<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityFO">
							<label class="col-md-5 control-label">Qty(MT)FO</label>
							<div class="col-md-7">
						             <input type="text" class="form-control input-sm"  id="QuantityFO{{trIndex}}" ng-model="row.quantityFO" name="QuantityFO"/>
						     </div>
						</div>
						</fieldset>
						</div>
				    </td> 		             	
		       </tr>
	     	</tbody>
         </table>
        <div class="row">
	        <div class="col-sm-12">
	        	<div class="form-group " style="display: flex;justify-content: flex-end;">
		          <label class="col-md-1 control-label bold">Total </label>		
		           <div class="col-md-1" id="totals">
           
		         	<input type="text" class="form-control input-sm text-right" id="totaltcDebit" ng-model="journalVoucher.totalLocaDebitAmt | number:2" readonly>
		         </div>
		         <div class="col-md-1" id="totals">
		         	<input type="text" class="form-control input-sm text-right" id="totalbcDebit" ng-model="journalVoucher.totalLocalCreditAmt | number:2" readonly>
		         </div>  
		                
		         <div class="col-md-1" id="totals">
           
		         	<input type="text" class="form-control input-sm text-right" id="totaltcDebit" ng-model="journalVoucher.totalTcDebitAmt | number:2" readonly>
		         </div>
		         <div class="col-md-1" id="totals">
		         	<input type="text" class="form-control input-sm text-right" id="totalbcDebit" ng-model="journalVoucher.totalBcDebitAmt | number:2" readonly>
		         </div>
		         <div class="col-md-1" id="totals">
		          <input type="text" class="form-control input-sm text-right" id="totaltcCredit" ng-model="journalVoucher.totalTcCreditAmt | number:2" readonly>
		         </div>
		         <div class="col-md-1" id="totals">
		          <input type="text" class="form-control input-sm text-right" id="totalbcCredit" ng-model="journalVoucher.totalBcCreditAmt | number:2" readonly>
		         </div>
		       </div>
		       
	        </div> <!-- /col-sm-12 -->
        </div> <!-- /row -->
        
        <br>
        <button class="btn btn-primary" ng-if="(journalVoucher.jvInvoiceDtl && journalVoucher.jvInvoiceDtl.length > 0) || (journalVoucher.jvCreditorInvoiceDtl && journalVoucher.jvCreditorInvoiceDtl.length > 0)"
                ng-click="toggleInvoiceDetails()">
            {{ showInvoiceDetails ? 'Hide Invoice Details' : 'Show Invoice Details' }}
        </button>

        <table ng-show="showInvoiceDetails" class="table table-striped b-t b-light" style="width:90%;margin:10px auto;"
               border="1" cellspacing="0" cellpadding="2">
            <thead>
                <tr>
                    <th class="text-center">Invoice No</th>
                    <th class="text-center">Invoice Posted Date</th>
                    <th class="text-center">Currency</th>
                    <th class="text-center">Ex-Rate</th>
                    <th class="text-center">Received TC Amount</th>
                    <th class="text-center">Received BC Amount</th>
                </tr>
            </thead>
            <tbody>
                <tr ng-repeat="objDet in journalVoucher.jvInvoiceDtl">
                    <td>{{objDet.invoice}}</td>
                    <td class="text-center">{{objDet.allotedDt}}</td>
                    <td class="text-center">{{objDet.currency}}</td>
                    <td class="text-center">{{objDet.exchangeRate}}</td>
                    <td class="text-right">{{objDet.rcdAmtLocal | number:2}}</td>
                    <td class="text-right">{{objDet.rcdAmtUsd | number:2}}</td>
                </tr>
            </tbody>
        </table>

        <%-- Trade Creditors (20010001) invoice allocation - jv_creditor_inv_dtl --%>
        <table ng-show="showInvoiceDetails && journalVoucher.jvCreditorInvoiceDtl && journalVoucher.jvCreditorInvoiceDtl.length > 0"
               class="table table-striped b-t b-light" style="width:90%;margin:10px auto;"
               border="1" cellspacing="0" cellpadding="2">
            <thead>
                <tr>
                    <th class="text-center">Supplier</th>
                    <th class="text-center">Invoice No</th>
                    <th class="text-center">Allocated Date</th>
                    <th class="text-center">Currency</th>
                    <th class="text-center">Ex-Rate</th>
                    <th class="text-center">Paid TC Amount</th>
                    <th class="text-center">Paid BC Amount</th>
                </tr>
            </thead>
            <tbody>
                <tr ng-repeat="objCr in journalVoucher.jvCreditorInvoiceDtl">
                    <td class="text-center">{{objCr.acctHead}}</td>
                    <td>{{objCr.invoice}}</td>
                    <td class="text-center">{{objCr.allotedDt}}</td>
                    <td class="text-center">{{objCr.currency}}</td>
                    <td class="text-center">{{objCr.exchangeRate}}</td>
                    <td class="text-right">{{objCr.payAmtLocal | number:2}}</td>
                    <td class="text-right">{{objCr.payAmtUsd | number:2}}</td>
                </tr>
            </tbody>
        </table>
        <br>

         <div class="row">
          <div class="col-md-12">
          	<div class="form-actions">
	           	<button class="btn btn-danger" ng-if="journalTable!=true" ng-click="cancel()" type="button"><i class="fa fa-close"></i>
	            Cancel
	           	</button>
             <button class="btn btn-danger" ng-if="journalTable==true" ng-click="cancel1()" type="button"><i class="fa fa-close"></i>
             Cancel
             </button>
	           	<button class="btn btn-success" ng-if="journalTable!=true" ng-click="printJournalVoucherDiv(journalVoucher.jvNumber)"  type="button">
	        	  Print
	          	</button>
           	</div> <!-- /form-actions -->
          </div> <!-- /col-sm-12 -->
         </div> <!-- /row -->        
       </div> <!-- /table-responsive -->     
   </form>
  </div>
 </div>
</div>
