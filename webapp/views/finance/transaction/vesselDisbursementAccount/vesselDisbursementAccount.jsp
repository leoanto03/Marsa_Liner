<style>
.table td {
	padding: 3px !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="disbursementAccountForm"
				novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group" ng-if="isEdit=='true'" ng-hide="true">
								<label class="col-md-4 control-label"> Disbursement Code
									<span style="color: red;">*</span>
								</label> <label class="col-md-1 control-label">{{disbursementAccount.disbursemnetCode}}</label>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Agent <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!-- 		         					<input type="text" placeholder="Search Supplier" ng-model="disbursementAccount.supplierCode" name="supplierCode"
                                          typeahead="c  as c.supplierName for c in supplierList | filter:$viewValue | limitTo:10" 
                                          typeahead-on-select='setCurrency($item, $model, $label)' 
                                          class="form-control input-sm" required >
                                           -->
									<selectivity list="supplierList"
										property="disbursementAccount.supplierCode"
										ng-model="disbursementAccount.supplierCode" id="supplierCode"
										name="supplierCode" object="tempDropDownObj"
										validation="required" friendly-name="Supplier"
										form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							
							



							<div class="form-group">
								<label class="col-md-4 control-label">Month/Year <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-3">
									<selectivity list="monthList"
										property="disbursementAccount.month"
										ng-model="disbursementAccount.month" id="month" name="month"
										validation="required" friendly-name="Month"
										form-name="disbursementAccountForm"></selectivity>
								</div>
								<div class="col-md-2">
									<selectivity list="yearList"
										property="disbursementAccount.year"
										ng-model="disbursementAccount.year" id="year" name="year"
										validation="required" friendly-name="year"
										form-name="disbursementAccountForm"></selectivity>
								</div>
								<!-- <i class="fa fa-info-circle  text" data-ng-click="mda(disbursementAccount.supplierCode)"></i> -->
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
						
						<div class="form-group">
								<label class="col-md-4 control-label">Company <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="companyList"
										ng-model="disbursementAccount.companyCode"
										property="disbursementAccount.companyCode" id="companyCode"
										name="companyCode" validation="required"
										friendly-name="Company" form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Port <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									
									<selectivity list="portList" 
										property="disbursementAccount.portCode"
										ng-model="disbursementAccount.portCode" id="portCode"
										name="portCode" object="tempDropDownObj" validation="required"
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>
							
							
						</fieldset>
					</div>
				</div>
				
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" id="savebt" ng-model="savebt"
								type="button"
								ng-click="searchList()">
								
								 Search
							</button>

							<!-- <button class="btn btn-success" id="final" ng-model="final"
								type="button"
								ng-click="submitFinal(disbursementAccountForm,disbursementAccount)">
								Submit</button> -->


							<button class="btn btn-info" type="button" 
								ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<!-- <button class="btn btn-success" id="updatebt" type="button"
								ng-if="isEdit=='true'"
								ng-click="submit(disbursementAccountForm,disbursementAccount)">
								<i class="fa fa-save"></i> Update
							</button> -->


							<!-- <button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button> -->
						</div>
					</div>
				</div>
				<br>
				<div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>



							<tr>

								<th colspan=5></th>
								<th colspan=2 class="text-center">Disbursement Amount As per System</th>
								<th colspan=2 class="text-center">Disbursement Amount As per Agent</th>
								<th colspan=2 class="text-center">Pending Disbursement Amount</th>
								<th colspan=1></th>

							</tr>

							<tr>
								<!-- <th colspan=1 class="width_1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectall"
										ng-click="selectAll(selectall)"> <i></i>
								</label></th> -->
								<th colspan=1 class="width_8 text-center">Sailing Date<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_8 text-center">Vessel<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_8 text-center">Voyage</th>
								
								<th colspan=1 class="width_8 text-center">Port</th>
								
								<th colspan=1 class="width_8 text-center">Status</th>
											
								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"></span></th>
								<th colspan=1 class="width_10 text-center">BC Amt<span
									style="color: red;"></span></th>



								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_10 text-center">BC Amt<span
									style="color: red;"></span></label></th>
								
								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_10 text-center">BC Amt<span
									style="color: red;"></span></label></th>	
								
								<th colspan=1 class="width_2 text-center">Remarks</th>	
								
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables">
							
							<tr>
							
							<td align='left'>{{row.sailedDate}}</td>
							<td align='left'>{{row.vesselName}}</td>
							<td align='left'>
							<a ng-click="add(disbursementAccount,row.voyageNo,row.portCode,row.vesselCode)"> 
							<span class=" text-center tool-tip-span font-blue">{{row.voyageNo}}</span></a></td>
							<td align='left'>{{row.portCode}}</td>
							<td align='left'>{{row.status}}</td>
							<td align='right'>{{row.totalUsdAmount}}</td>
							<td align='right'>{{row.totalLocalAmount}}</td>
							<td align='right'>{{row.totalUsdAmount1}}</td>
							<td align='right'>{{row.totalLocalAmount1}}</td>
							<td align='right'>{{row.totalUsdAmount2}}</td>
							<td align='right'>{{row.totalLocalAmount2}}</td>
							<td align='center'><i class="fa fa-plus" tooltip="Add Remarks"
          data-ng-click="addRemarks(row)"></i></td>

							</tr>

							

							

						</tbody>
					</table>
					

					


					<!-- <div class="col-md-12">
						<div class="form-group" style="margin-right: 96px;">
							<label class="col-md-7 control-label" >Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 13px;"
									ng-model="disbursementAccount.totalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="disbursementAccount.totalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="disbursementAccount.totalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>


						</div>

					</div> -->


					<!-- <div class="col-md-12">
						<div class="form-group" style="margin-right: 122px;">
							<label class="col-md-7 control-label"><B>GRAND TOTAL</B>
							</label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.grandtotalActualTCAmount | number:2"
									readonly name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 13px;"
									ng-model="disbursementAccount.grandtotalActualBCAmount | number:2"
									readonly name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="disbursementAccount.grandtotalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="disbursementAccount.grandtotalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div> -->

					
					<!-- <div class="" ng-repeat="(tIndex, crtable) in disbursementAccount.credittables">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1"></th>
            <th colspan=1 class="width_10 text-center">Port Expences</th>
            <th colspan=1 class="width_10 text-center">Sub Group Acct.</th>
            <th colspan=1 class="width_13 text-center">Account Head</th>
            <th colspan=1 class="width_10 text-center">Invoice No.</th>
            <th colspan=1 class="width_10 text-center">Ref. ID</th>
            <th colspan=1 class=" width_10 text-center">Currency</th>
            <th colspan=1 class=" width_10 text-center">Rate</th>            
            <th colspan=1 class=" width_10 text-center">Amount</th>            
            <th colspan=1 class="width_10 text-center">Amount (USD)</th>
            <th colspan=1 class="width_1"></th>          
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in crtable.crTblRow" >
         <tr>
             <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
                       
           <td>
              <div class="row">
               <div class="col-xs-12">
             <input type="text" placeholder="Search Account Head" ng-model="row.expenseType" name="expenseType0{{trIndex}}"
                                          typeahead="ac.id as ac.text for ac in portExpList | filter:$viewValue | limitTo:10" 
                                          class="form-control input-sm" required >
              <selectivity  list="portExpList" property="row.expenseType" id="expenseType0{{trIndex}}" object="tempDropDownObj"></selectivity>                              
   
            </div>
           </div>
          </td>
           <td>
              <div class="row">
               <div class="col-xs-12">
                             
                     <input type="text" placeholder="Search Sub Group Account" ng-model="row.subGroupAcct" id="subGroupAcct0{{trIndex}}"
                                          typeahead="ac  as ac.text for ac in subGroupAcctLsit | filter:$viewValue | limitTo:10"  typeahead-on-select='fetchAcctHeadDescription($item, row, $label)'
                                          class="form-control input-sm" required >
                                          
             <selectivity  list="subGroupAcctLsit" property="row.subGroupAcctCode" id="subGroupAcctCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                                          
            </div>
           </div>
          </td>
          <td>
              <div class="row">
               <div class="col-xs-12">
               <selectivity  list="acctHeadList" property="row.accountHeadCode" id="accountHeadCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                <input type="text" placeholder="Search Account Head" ng-model="row.accountHeadCode" name="accountHeadCode0{{trIndex}}"
                                          typeahead="ac as ac.text for ac in acctHeadList | filter:$viewValue | limitTo:10"  typeahead-on-select='setAcctHeadCode($item, row, $label)'
                                          class="form-control input-sm" required >               
          
            </div>
           </div>
          </td>
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="invoiceNo0{{trIndex}}" data-ng-model="row.invoiceNo" required />
                 </div>
                </div>
             </td>
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="refId0{{trIndex}}" data-ng-model="row.refId" required />
                 </div>
                </div>
             </td>
             <td class="width_10">
              <div class="row" >
               <div class="col-xs-12"> 
                <selectivity  list="currencyList" property="row.currencyCode" id="currencyCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                  <input type="text" placeholder="Search Currecny" ng-model="row.currencyCode" name="currencyCode0{{trIndex}}"
                                          typeahead="ac.id  as ac.id for ac in currencyList | filter:$viewValue | limitTo:10"  typeahead-on-select='setExchangeRate($item, $model, $label)'
                                          class="form-control input-sm" required >
                 </div>
                </div>
            
             </td>
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="exchangeRate0{{trIndex}}" data-ng-model="row.exchangeRate" required />
                 </div>
                </div>
             </td>
             <td>
              <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="localAmount0{{trIndex}}" data-ng-model="row.localAmount" 
                ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" ng-keyup="amountCalculation(row.localAmount,trIndex,row)" required />
                 </div>
                </div>
             </td>
             <td>
              <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="usdAmount0{{trIndex}}" data-ng-model="row.usdAmount" required />
                 </div>
                </div>
             </td>
       </tr>
       </tbody>
      </table>      
      <div class="padding-right-5" >
       <div class="col-xs-4"> 
           <button ng-click="addRow(crtable)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeRow(crtable)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
           </div>
            <div class="col-xs-5 text-right">
            SUB TOTAL
            </div>
           <div class="col-xs-3"> 
            <div class="col-xs-1"> </div>
            <div class="col-xs-5"> 
            <input type="text" class="form-control input-sm" name="totalLocalAmount" data-ng-model="disbursementAccount.totalLocalAmount" required />
            </div>
            <div class="col-xs-5"> 
             <input type="text" class="form-control input-sm" name="totalUsdAmount" data-ng-model="disbursementAccount.totalUsdAmount" required />
             </div>
             </div>
      </div> /padding-right-5 - /AddOrRmvebtn
 </div>  -->
					<!--      <div class="row">
           <div class="col-md-12">      
                     <div class="col-xs-4"> 
         
         </div>
            <div class="col-xs-5 text-right">
           GRAND TOTAL
            </div>
           <div class="col-xs-3"> 
            <div class="col-xs-1"> </div>
            <div class="col-xs-5"> 
            <input type="text" class="form-control input-sm" name="grandTotalLocalAmount" data-ng-model="disbursementAccount.grandTotalLocalAmount" required />
            </div>
            <div class="col-xs-5"> 
             <input type="text" class="form-control input-sm" name="grandTotalUsdAmount" data-ng-model="disbursementAccount.grandTotalUsdAmount" required />
             </div>
             </div>   
           </div>
         </div> -->
				</div>


		<br><br>
		<div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>

							<tr>
							<th class="text-center" colspan=12 >PRIOR PERIOD VDA'S</th>
							</tr>

							<tr>

								<th colspan=5></th>
								<th colspan=2 class="text-center">Disbursement Amount As per System</th>
								<th colspan=2 class="text-center">Disbursement Amount As per Agent</th>
								<th colspan=2 class="text-center">Pending Disbursement Amount</th>
								<th colspan=1></th>

							</tr>

							<tr>
								<!-- <th colspan=1 class="width_1"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]" ng-model="selectall"
										ng-click="selectAll(selectall)"> <i></i>
								</label></th> -->
								<th colspan=1 class="width_8 text-center">Sailing Date<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_8 text-center">Vessel<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_8 text-center">Voyage</th>
								
								<th colspan=1 class="width_8 text-center">Port</th>
								
								<th colspan=1 class="width_8 text-center">Status</th>
											
								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"></span></th>
								<th colspan=1 class="width_10 text-center">BC Amt<span
									style="color: red;"></span></th>



								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_10 text-center">BC Amt<span
									style="color: red;"></span></label></th>
								
								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"></span></label></th>
								<th colspan=1 class="width_10 text-center">BC Amt<span
									style="color: red;"></span></label></th>	
								
								<th colspan=1 class="width_2 text-center">Remarks</th>	
								
							</tr>
						</thead>
						<tbody
							ng-repeat="(trIndex, row) in disbursementAccount.credittables">
							
							<tr>
							
							<td align='left'>{{row.sailedDate}}</td>
							<td align='left'>{{row.vesselName}}</td>
							<td align='left'>{{row.voyageNo}}</td>
							<td align='left'>{{row.portCode}}</td>
							<td align='left'>{{row.status}}</td>
							<td align='right'>{{row.totalUsdAmount}}</td>
							<td align='right'>{{row.totalLocalAmount}}</td>
							<td align='right'>{{row.totalUsdAmount1}}</td>
							<td align='right'>{{row.totalLocalAmount1}}</td>
							<td align='right'>{{row.totalUsdAmount2}}</td>
							<td align='right'>{{row.totalLocalAmount2}}</td>
							<td align='center'><i class="fa fa-plus" tooltip="Add Remarks"
          data-ng-click="addRemarks(row)"></i></td>

							</tr>

							

							

						</tbody>
					</table>
					

					


					<!-- <div class="col-md-12">
						<div class="form-group" style="margin-right: 96px;">
							<label class="col-md-7 control-label" >Total </label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.totalActualTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 13px;"
									ng-model="disbursementAccount.totalActualBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="disbursementAccount.totalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="disbursementAccount.totalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>


						</div>

					</div> -->


					<!-- <div class="col-md-12">
						<div class="form-group" style="margin-right: 122px;">
							<label class="col-md-7 control-label"><B>GRAND TOTAL</B>
							</label>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 100px"
									ng-model="disbursementAccount.grandtotalActualTCAmount | number:2"
									readonly name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 13px;"
									ng-model="disbursementAccount.grandtotalActualBCAmount | number:2"
									readonly name="BC Total" placeholder="0.0">
							</div>

							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 20px;"
									ng-model="disbursementAccount.grandtotalTCAmount | number:2" readonly
									name="TC Total" placeholder="0.0">
							</div>
							<div class="col-md-1" >
								<input type="text" class="form-control input-sm text-right"
									style="width: 95px;margin-left: 27px;"
									ng-model="disbursementAccount.grandtotalBCAmount | number:2" readonly
									name="BC Total" placeholder="0.0">
							</div>
						</div>

					</div> -->

					
					<!-- <div class="" ng-repeat="(tIndex, crtable) in disbursementAccount.credittables">
      <table class="table table-striped b-t b-light">
        <thead>
          <tr>
            <th colspan=1 class="width_1"></th>
            <th colspan=1 class="width_10 text-center">Port Expences</th>
            <th colspan=1 class="width_10 text-center">Sub Group Acct.</th>
            <th colspan=1 class="width_13 text-center">Account Head</th>
            <th colspan=1 class="width_10 text-center">Invoice No.</th>
            <th colspan=1 class="width_10 text-center">Ref. ID</th>
            <th colspan=1 class=" width_10 text-center">Currency</th>
            <th colspan=1 class=" width_10 text-center">Rate</th>            
            <th colspan=1 class=" width_10 text-center">Amount</th>            
            <th colspan=1 class="width_10 text-center">Amount (USD)</th>
            <th colspan=1 class="width_1"></th>          
          </tr>
        </thead>
        <tbody ng-repeat="(trIndex, row) in crtable.crTblRow" >
         <tr>
             <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
                       
           <td>
              <div class="row">
               <div class="col-xs-12">
             <input type="text" placeholder="Search Account Head" ng-model="row.expenseType" name="expenseType0{{trIndex}}"
                                          typeahead="ac.id as ac.text for ac in portExpList | filter:$viewValue | limitTo:10" 
                                          class="form-control input-sm" required >
              <selectivity  list="portExpList" property="row.expenseType" id="expenseType0{{trIndex}}" object="tempDropDownObj"></selectivity>                              
   
            </div>
           </div>
          </td>
           <td>
              <div class="row">
               <div class="col-xs-12">
                             
                     <input type="text" placeholder="Search Sub Group Account" ng-model="row.subGroupAcct" id="subGroupAcct0{{trIndex}}"
                                          typeahead="ac  as ac.text for ac in subGroupAcctLsit | filter:$viewValue | limitTo:10"  typeahead-on-select='fetchAcctHeadDescription($item, row, $label)'
                                          class="form-control input-sm" required >
                                          
             <selectivity  list="subGroupAcctLsit" property="row.subGroupAcctCode" id="subGroupAcctCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                                          
            </div>
           </div>
          </td>
          <td>
              <div class="row">
               <div class="col-xs-12">
               <selectivity  list="acctHeadList" property="row.accountHeadCode" id="accountHeadCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                <input type="text" placeholder="Search Account Head" ng-model="row.accountHeadCode" name="accountHeadCode0{{trIndex}}"
                                          typeahead="ac as ac.text for ac in acctHeadList | filter:$viewValue | limitTo:10"  typeahead-on-select='setAcctHeadCode($item, row, $label)'
                                          class="form-control input-sm" required >               
          
            </div>
           </div>
          </td>
            <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="invoiceNo0{{trIndex}}" data-ng-model="row.invoiceNo" required />
                 </div>
                </div>
             </td>
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="refId0{{trIndex}}" data-ng-model="row.refId" required />
                 </div>
                </div>
             </td>
             <td class="width_10">
              <div class="row" >
               <div class="col-xs-12"> 
                <selectivity  list="currencyList" property="row.currencyCode" id="currencyCode0{{trIndex}}" object="tempDropDownObj"></selectivity>
                  <input type="text" placeholder="Search Currecny" ng-model="row.currencyCode" name="currencyCode0{{trIndex}}"
                                          typeahead="ac.id  as ac.id for ac in currencyList | filter:$viewValue | limitTo:10"  typeahead-on-select='setExchangeRate($item, $model, $label)'
                                          class="form-control input-sm" required >
                 </div>
                </div>
            
             </td>
             <td class="width_10">
             <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="exchangeRate0{{trIndex}}" data-ng-model="row.exchangeRate" required />
                 </div>
                </div>
             </td>
             <td>
              <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="localAmount0{{trIndex}}" data-ng-model="row.localAmount" 
                ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" ng-keyup="amountCalculation(row.localAmount,trIndex,row)" required />
                 </div>
                </div>
             </td>
             <td>
              <div class="row" >
               <div class="col-xs-12"> 
                <input type="text" class="form-control input-sm" name="usdAmount0{{trIndex}}" data-ng-model="row.usdAmount" required />
                 </div>
                </div>
             </td>
       </tr>
       </tbody>
      </table>      
      <div class="padding-right-5" >
       <div class="col-xs-4"> 
           <button ng-click="addRow(crtable)" class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled="" type="button">
            <i class="fa fa-plus"></i>
           </button>
           <button ng-click="removeRow(crtable)" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
            <i class="fa  fa-trash-o"></i>
           </button>
           </div>
            <div class="col-xs-5 text-right">
            SUB TOTAL
            </div>
           <div class="col-xs-3"> 
            <div class="col-xs-1"> </div>
            <div class="col-xs-5"> 
            <input type="text" class="form-control input-sm" name="totalLocalAmount" data-ng-model="disbursementAccount.totalLocalAmount" required />
            </div>
            <div class="col-xs-5"> 
             <input type="text" class="form-control input-sm" name="totalUsdAmount" data-ng-model="disbursementAccount.totalUsdAmount" required />
             </div>
             </div>
      </div> /padding-right-5 - /AddOrRmvebtn
 </div>  -->
					<!--      <div class="row">
           <div class="col-md-12">      
                     <div class="col-xs-4"> 
         
         </div>
            <div class="col-xs-5 text-right">
           GRAND TOTAL
            </div>
           <div class="col-xs-3"> 
            <div class="col-xs-1"> </div>
            <div class="col-xs-5"> 
            <input type="text" class="form-control input-sm" name="grandTotalLocalAmount" data-ng-model="disbursementAccount.grandTotalLocalAmount" required />
            </div>
            <div class="col-xs-5"> 
             <input type="text" class="form-control input-sm" name="grandTotalUsdAmount" data-ng-model="disbursementAccount.grandTotalUsdAmount" required />
             </div>
             </div>   
           </div>
         </div> -->
				</div>


				<br>
				<!-- <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" id="savebt" ng-model="savebt"
								type="button"
								ng-click="submit(disbursementAccountForm,disbursementAccount)"
								ng-if="isEdit!='true'">
								<i class="fa fa-plus"></i> Save
							</button>

							<button class="btn btn-success" id="final" ng-model="final"
								type="button"
								ng-click="submitFinal(disbursementAccountForm,disbursementAccount)">
								Submit</button>


							<button class="btn btn-info" type="button" ng-if="isEdit!='true'"
								ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-success" id="updatebt" type="button"
								ng-if="isEdit=='true'"
								ng-click="submit(disbursementAccountForm,disbursementAccount)">
								<i class="fa fa-save"></i> Update
							</button>


							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div> -->
			</form>
		</div>
	</div>
</div>

<script type="text/ng-template" id="ocrApproval">  
 
<div class="wrapper-md" style="height:230px;">
  <div class="panel-body padding-0">
	<legend>VESSEL DISBURSEMENT ACCOUNT</legend>
    <div class="row">
 

<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Remarks</label>
		<div class="col-md-4">
			<textarea id="narration" ng-model="mdaAccounting.narration" name="narration" friendly-name="narration" validation="required" 
			        class="custom-scroll width_100" rows="05"></textarea>
		</div>   
    </div>

			
            <button class="btn btn-info" align="right" type="button" id="approveBtn" ng-click="confirmDialogOCR()" style="margin-left: 325px;">OK</button>
      		<button class="btn btn-danger" align="right" ng-click="closeDialog()" >Cancel</button>           
          
  </div>
 </div>




  </script>

 
 
 
 
 
 
 
 
 