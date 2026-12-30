<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	
	

<script src="duplicate.js"></script>
	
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
     <a>Journal Voucher DF View</a>
    </li>
   </ol>
  </div>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="journalVoucherDFForm" >
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
     	
	    <div class="col-sm-4 col-msd-4 col-lg-4">
	    	<div class="form-group">
	        	<label for="inputPassword" class="control-label col-md-6">JV Date</label>
		        <div class="col-md-6">
<!-- 	                   <ng-bs3-datepicker data-ng-model="journalVoucher.dataOfIssue" id="dataOfIssue" name="dataOfIssue"  friendly-name="From Date" readonly> -->
<!-- 	                   <input type="text" validation="required" friendly-name="dataOfIssue" id="dataOfIssue" class="text-right form-control input-sm" ng-model="journalVoucher.dataOfIssue" name="dataOfIssue" /> -->
       <ng-bs3-datepicker data-ng-model="journalVoucher.dataOfIssue" id="dataOfIssue" name="dataOfIssue" form-name="journalVoucherForm"   friendly-name="JV Date"/>
	             <!--  </div> -->
		        </div>
	       	</div>
	    </div>
	    <div class="col-sm-4 col-msd-4 col-lg-4">
	    	<div class="form-group">
		       	<label for="inputPassword" class="control-label col-md-6 col-lg-6">Narration</label>
		       	<div class="col-md-6">
			        <textarea id="txtNarration" ng-model="journalVoucher.narration" name="Narration" friendly-name="Narration" 
			        class="custom-scroll width_100" rows="2" ng-disabled = true></textarea>
		       	</div>
	      	</div>
	    </div>
	    
	    			<div class="col-sm-4 col-msd-4 col-lg-4">
	    				<div class="form-group">
									<label class="col-md-7 control-label">Exg. Rate Loss/Gain <span
										style="color: red;"></span></label>
									
									<div class="col-md-5">
									 <input type="text" friendly-name="autoFlag" id="autoFlag" class="text-right form-control input-sm" ng-model="journalVoucher.autoFlag" name="autoFlag" readonly/>
<!-- 									<selectivity list="activeList" -->
<!-- 										property="journalVoucher.autoFlag" -->
<!-- 										ng-model="journalVoucher.autoFlag" id="autoFlag" -->
<!-- 										name="autoFlag" -->
<!-- 										friendly-name="autoFlag" form-name="journalVoucherForm" readonly></selectivity>  -->
									</div>
									
							</div>
						</div>
	    
	    
	    <div class="col-sm-4 col-md-4 col-lg-4">
	    </div>
     </div> <!-- /col-sm-12 -->
   </div> <!-- /row -->
        
       <div class="table-responsive clear">
          <table class="table table-striped b-t b-light">
	          <thead>
		          <tr>
			          <th class="width_1 text-center padding-both-side-2"></th>
			          <!-- <th class="text-center padding-both-side-2">Sub Group</th> -->
			          <th class="width_10 text-center padding-both-side-2">Company</th>
			          <th class="width_10 text-center padding-both-side-2">Account Head</th>
			          <th class="width_10 text-center padding-both-side-2">Sub Account Code</th>
			          <th class="width_10 text-center padding-both-side-2">Narration</th>
			          <th class="width_6 text-center padding-both-side-2">Cur</th>
			          <th class="width_6 text-center padding-both-side-2">Rate</th>
			          <th class="width_6 text-center padding-both-side-2">TC Debit</th>
			          <th class="width_6 text-center padding-both-side-2">BC Debit</th>
			          <th class="width_6 text-center padding-both-side-2">TC Credit</th>
			          <th class="width_6 text-center padding-both-side-2">BC Credit</th>
		          </tr>
	          </thead>
	          <!-- <tbody ng-repeat="(trIndex, row) in table.row" ng-controller="tableCtrl"> -->
	          <tbody ng-repeat="(trIndex, row) in journalVoucher.tables">	          
		          <tr>
		          	<td class="padding-both-side-2">
		            	<label class="i-checks m-b`-none"> <input type="checkbox" ng-model="row.select" id="select{{trIndex}}" /><i></i></label>						
		            </td>
		            <td class="padding-both-side-2">
		            	<input type="text" friendly-name="{{ 'Row' + $index + '(Company)'}}" property="row.companyCode"  id="companyCode{{trIndex}}" class="text-right form-control input-sm" ng-model="row.companyCode" name="companyCode{{trIndex}}" readonly/>
<!-- 		            	<selectivity  list="companyList" property="row.companyCode" id="companyCode{{trIndex}}" ng-model="row.companyCode" -->
<!-- 		            	name="companyCode{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Company)'}}" form-name="journalVoucherForm"></selectivity> -->
		            	<!-- <selectivity ng-if="!isEdit" list="companyList" property="row.companyCode" id="companyCode{{trIndex}}" ng-model="row.companyCode"
		            	name="companyCode{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Company)'}}" form-name="journalVoucherForm"></selectivity> -->
		            </td>
		            <td class="padding-both-side-2">
<!-- 		            	<selectivity  list="accountHeadList" property="row.accountCode" ng-model="row.accountCode" id="txtAccountCode{{trIndex}}" -->
<!-- 		            	 name="AccountCode{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Account Head)'}}" form-name="journalVoucherForm"></selectivity> -->
		            	 
		            	 <input type="text" friendly-name="{{ 'Row' + $index + '(Account Code)'}}" property="row.accountCode"  id="accountCode{{trIndex}}"
		            	  class="text-right form-control input-sm" ng-model="row.accountCode" name="accountCode{{trIndex}}" readonly/>
		            </td>
					<td>
<!-- 						<div class="col-xs-12" ng-if="!row.isSubAccountCode"> -->
<!-- 		            		<selectivity list="row.subAccountCodeList" -->
<!-- 								property="row.subAccountCode" -->
<!-- 								id="txtSubAccountCode{{trIndex}}"  -->
<!-- 								ng-model="row.subAccountCode"  -->
<!-- 								name="txtSubAccountCode{{trIndex}}" -->
<!-- 								friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}" -->
<!-- 								form-name="journalVoucherForm" -->
<!-- 								disabled="!row.isSubAccountCode"> -->
<!-- 							</selectivity> -->
<!-- 							</div> -->
<!-- 						 	   <div class="col-xs-12" ng-if="row.isSubAccountCode && row.isSubAccountCodeCHA"> -->
<!-- 							<selectivity list="row.subAccountCodeList" -->
<!-- 								property="row.subAccountCode"  -->
<!-- 								id="txtSubAccountCode{{trIndex}}"  -->
<!-- 								ng-model="row.subAccountCode"  -->
<!-- 								name="txtSubAccountCode{{trIndex}}" validation="required" -->
<!-- 								friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}" -->
<!-- 								form-name="journalVoucherForm" -->
<!-- 								> -->
<!-- 							</selectivity> -->
<!-- 						</div> -->
						
<!-- 						<div class="col-xs-12" ng-if="row.isSubAccountCode && !row.isSubAccountCodeCHA"> -->
<!-- 							<selectivity list="row.subAccountCodeList" -->
<!-- 								property="row.subAccountCode" -->
<!-- 								id="txtSubAccountCode{{trIndex}}"  -->
<!-- 								ng-model="row.subAccountCode"  -->
<!-- 								name="txtSubAccountCode{{trIndex}}" -->
<!-- 								friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}" -->
<!-- 								form-name="journalVoucherForm" -->
<!-- 								> -->
<!-- 							</selectivity> -->
<!-- 						</div> -->

 <input type="text" friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}" property="row.subAccountCode"  id="subAccountCode{{trIndex}}"
		            	  class="text-right form-control input-sm" ng-model="row.subAccountCode" name="subAccountCode{{trIndex}}" readonly/>


						
					</td>
					<td class="padding-both-side-2">
					<textarea ng-model="row.narration"
		            	name="narration{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Narration)'}}"  
			        class="custom-scroll width_100" rows="2" ng-disabled = true></textarea>
<!-- 		            	<input type="text" class="form-control input-sm journalVoucher-textBox" ng-model="row.narration" -->
<!-- 		            	name="narration{{trIndex}}" validation="required" friendly-name="{{ 'Row' + $index + '(Narration)'}}" readonly> -->
		            </td>
		            <td class="padding-both-side-2">
		             	<div class="col-xs-12">
										<input type="text"
											class="form-control input-sm journalVoucher-textBox"
											ng-model="row.currency" name="currency{{trIndex}}"
											validation="required"
											friendly-name="{{ 'Row' + $index + 'Currency'}}" readonly>
									</div>
		             	
		            </td>	 
		            <td class="padding-both-side-2">
		             	<div class="col-xs-12">
										<input type="text"
											class="form-control input-sm journalVoucher-textBox"
											ng-model="row.exchangeRate" name="exchangeRate{{trIndex}}"
											friendly-name="{{ 'Row' + $index + 'exchangeRate'}}" readonly>
									</div>
		             	
		            </td>	           
		            <td class="padding-both-side-2">
		            	<input type="text" class="form-control input-sm journalVoucher-textBox text-right" ng-model="row.tcDebitAmount" ng-keyup="numberCheck(row)" ng-change="TCtoBCAmountCalculationForPartyAccountDetTbl(row.tcDebitAmount,trIndex,row)"
		            	name="tcDebitAmount{{trIndex}}" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Debit Should be 2 digit|required" friendly-name="{{ 'Row' + $index + '(TC Debit Amount)'}}" >
		            </td>
		            <td class="padding-both-side-2">
		            	<input type="text" class="form-control input-sm journalVoucher-textBox text-right" ng-model="row.bcDebitAmount" ng-keyup="numberCheck(row)" ng-blur="BCtoTCAmountCalculationForPartyAccountDetTbl(row.bcDebitAmount,trIndex,row)"
		            	name="bcDebitAmount{{trIndex}}" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Debit(USD) Should be 2 digit|required" friendly-name="{{ 'Row' + $index + '(BC Debit Amount)'}}" >
		            </td>
		            <td class="padding-both-side-2">
		            	<input type="text" class="form-control input-sm  journalVoucher-textBox text-right" ng-model="row.tcCreditAmount" ng-keyup="numberCheck(row)" ng-change="TCtoBCAmountCalculation(row.tcCreditAmount,trIndex,row)"
		            	name="tcCreditAmount{{trIndex}}" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Credit Should be 2 digit|required" friendly-name="{{ 'Row' + $index + '(TC Credit Amount)'}}" >
		            </td>
		            <td class="padding-both-side-2">
		            	<input type="text" class="form-control input-sm journalVoucher-textBox text-right" ng-model="row.bcCreditAmount" ng-keyup="numberCheck(row)" ng-blur="BCtoTCAmountCalculation(row.bcCreditAmount,trIndex,row)"
		            	name="bcCreditAmount{{trIndex}}" validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC credit(USD) Should be 2 digit|required" friendly-name="{{ 'Row' + $index + '(BC Credit Amount)'}}" >
		            </td>
		          </tr>
	     	</tbody>
         </table>
         <div class="padding-right-5" id="AddOrRmvebtn">
	         <button ng-click="addRow(journalVoucher.tables)" class="btn btn-sm btn-info" type="button">
	         <i class="fa fa-plus"></i></button>
	         <button ng-click="removeRow(journalVoucher.tables)" class="btn btn-sm btn-danger" type="button">
	         <i class="fa fa-trash-o"></i></button>
         </div>
        <div class="row">
	        <div class="col-sm-12">
	        	<div class="form-group pull-right">
		          <label class="col-md-4 control-label">Total </label>		         
		         <div class="col-md-2" id="totals">
		         	<input type="text" class="form-control input-sm text-right" id="totaltcDebit" ng-model="totaltcDebit" readonly>
		         </div>
		         <div class="col-md-2" id="totals">
		         	<input type="text" class="form-control input-sm text-right" id="totalbcDebit" ng-model="totalbcDebit" readonly>
		         </div>
		         <div class="col-md-2" id="totals">
		          <input type="text" class="form-control input-sm text-right" id="totaltcCredit" ng-model="totaltcCredit" readonly>
		         </div>
		         <div class="col-md-2" id="totals">
		          <input type="text" class="form-control input-sm text-right" id="totalbcCredit" ng-model="totalbcCredit" readonly>
		         </div>
		       </div>
	        </div> <!-- /col-sm-12 -->
        </div> <!-- /row -->
        
         <div class="row">
          <div class="col-md-12">
          	<div class="form-actions">	       		
					
	          		 	 <button ng-model="add" class="btn btn-success ng-scope" type="button" class="btn btn-success" 
	              			ng-if="!viewDisable"
	        				ng-click="onSubmit(journalVoucherForm,journalVoucher,journalVoucher.tables)">
	        				<i class="fa fa-save"></i>Save
	       				</button>
	           	<button class="btn btn-danger" ng-click="cancel()" type="button"><i class="fa fa-close"></i> Close </button>
	         
           	</div> <!-- /form-actions -->
          </div> <!-- /col-sm-12 -->
         </div> <!-- /row -->        
       </div> <!-- /table-responsive -->     
   </form>
  </div>
 </div>
</div>	