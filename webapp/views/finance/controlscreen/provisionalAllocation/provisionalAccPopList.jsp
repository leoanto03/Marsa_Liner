
<style>
.ngdialog-overlay {
	
}

.ngdialog {
	z-index: 1000;
}

.selectivity-backdrop {
	z-index: 0;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 100%;
	width: 50%;
	position: absolute;
	top: 20%;
	right: 5%;
	left: 5%;
	margin: 0 auto;
}

.multiselect-container {
	overflow-y: scroll;
	max-height: 200px;
}
</style>

<div class="panel panel-default panel-default-form"
	style="border: 0px solid Red">
	<div class="panel-heading panel-heading-form font-bold">
			<center class="control-label" style="font-size: 16px;">Are you sure to Approve?</center>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" name="provisionalAccPopList" role="form"
			novalidate method="post">
			<div class="row">
			<div class="table-responsive" >
			 <table id="dt_basic" class="table table-striped table-bordered  dataTable no-footer"  width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">      
      <tr role="row">
      <th class="width_1"></th> 
       <th class=" width_10" >Expense</th>
      <!--  <th class=" width_10" >Expense Type</th> -->
       <th class=" width_10" >Account Name</th>
      <!--   <th class=" width_5" >Dis.TC Amt</th>
        <th class=" width_5" >Dis.BC Amt</th> -->
      <!--  <th class=" width_8">Est TC Amt</th> -->
       <th class=" width_5">Est Amt(USD)</th>
       <!-- <th class=" width_5">Exchange Rate</th> -->
       
       <th class=" width_10">Approved TC Amt</th>
       <th class=" width_10">Approved BC Amt(USD)</th>       
       <!-- <th class=" width_1" >Partial Alloc</th>
       <th class=" width_8">Balance Provision Amt(USD)</th>
        <th class=" width_8">Balance To Be Kept(USD)</th>
        <th class=" width_20" >Remarks</th> -->
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body" >
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(trIndex, objTranslationItem) in provisionalAllocation1">
        <td><label class="i-checks m-b-none"> <input type="checkbox" ng-click="setApproveAmountDefauldt(objTranslationItem,trIndex)" ng-model="objTranslationItem.select" id="select{{trIndex}}"><i></i></label></td> 
       <td class="width_10">
         <span tooltip="{{objTranslationItem.expenseName}}" class="tool-tip-span" ng-bind="objTranslationItem.expenseName"></span>
       </td>
       <!-- <td>
       	<span tooltip="{{objTranslationItem.expenseDesc}}" class="tool-tip-span" ng-bind="objTranslationItem.expenseDesc"></span>
       </td> -->
       <td class="width_10">
       <span ng-if='objTranslationItem.acctHeadName==null || objTranslationItem.acctHeadName==""'  ng-controller="disAllocTableCtrl">
       <!--  <selectivity list="accountList" property="row.acctHeadCode"
               id="acctHeadCode{{trIndex}}"  ng-model="row.acctHeadCode" name="acctHeadCode{{trIndex}}" validation="required"
               friendly-name="{{ 'Row' + $index + '(Account Head)'}}" form-name="provisionalAllocationForm"></selectivity> -->
                  <selectivity list="accountList" property="objTranslationItem.acctHeadCode" 
               id="acctHeadCode{{trIndex}}" ng-model="objTranslationItem.acctHeadCode" name="acctHeadCode{{trIndex}}" validation="required"
               friendly-name="{{ 'Row' + $index + '(Dr Account Head)'}}" form-name="provisionalAllocationForm"></selectivity>
       </span>
         <span  ng-if='objTranslationItem.acctHeadName!=null || objTranslationItem.acctHeadName!=""' tooltip="{{objTranslationItem.acctHeadName}}"  class="tool-tip-span" ng-bind="objTranslationItem.acctHeadName"></span>
       </td>
       <!--  <td class="width_5 text-right" style="background-color: lightsalmon">
        <span tooltip="{{objTranslationItem.disTcAmount}}" class="tool-tip-span text-right" ng-bind="objTranslationItem.disTcAmount"></span>
       </td>
       <td class="width_5 text-right" style="background-color: lightsalmon">
        <span tooltip="{{objTranslationItem.disBcAmount}}" class="tool-tip-span text-right" ng-bind="objTranslationItem.disBcAmount"></span>
       </td> -->
      
     <!--   <td class="width_8" style="background-color: orange">
        <span tooltip="{{objTranslationItem.estTcAmount}}" class="tool-tip-span" ng-bind="objTranslationItem.estTcAmount"></span>
       </td> -->
       <td class="width_5 text-right" style="background-color: orange">
        <span tooltip="{{objTranslationItem.estBcAmount}}" class="tool-tip-span text-right" ng-bind="objTranslationItem.estBcAmount | number:3"></span>
       </td>
      <!--  <td class="width_5 text-right" >
       
         <div class="col-xs-13">
           <input type="text" class="form-control input-sm text-right" id="exchangeRate{{trIndex}}" ng-model="objTranslationItem.exchangeRate" name="exchangeRate{{trIndex}}"
            validation="numeric|required"  step="0.01" 
            friendly-name="{{ 'Row' + $index + '(Exchange Rate))'}}" ng-blur="exchangeRateValidation(objTranslationItem.exchangeRate,trIndex,objTranslationItem)">
          </div>
       </td> -->
       
      <td>
         <div class="row">
          <div >
           <input type="text" class="form-control input-sm text-right" id="approvedTcAmount{{trIndex}}" ng-model="objTranslationItem.approvedTcAmount | number:3" name="approvedTcAmount{{trIndex}}"
            validation="numeric|required"  step="0.01" ng-keyup="amountCalculationTCTable(objTranslationItem.approvedTcAmount,trIndex,objTranslationItem)"
            friendly-name="{{ 'Row' + $index + '(Approved TC Amount)'}}" disabled="true">
          </div>
         </div>
        </td>
        <td>
         <div class="row">
          <div >
           <input type="text" class="form-control input-sm text-right" id="approvedBcAmount{{trIndex}}" ng-model="objTranslationItem.approvedBcAmount | number:3" name="approvedBcAmount{{trIndex}}"
            validation="numeric|required"  step="0.01" ng-keyup="amountCalculationBCTable(objTranslationItem.approvedBcAmount,trIndex,objTranslationItem)"
            ng-blur="exchangeRateValidation(objTranslationItem.exchangeRate,trIndex,objTranslationItem)" friendly-name="{{ 'Row' + $index + '(Approved BC Amount)'}}" disabled="true">
          </div>
         </div>
        </td>
        
      <!--  <td class="width_1">
       <selectivity list="approveTypeList" property="objTranslationItem.approveType" id="approveType"></selectivity>
       <label class="i-checks m-b-none"> <input type="checkbox" ng-click="setBalanceAmt(objTranslationItem)" ng-model="objTranslationItem.allocType" id="allocType{{trIndex}}"><i></i></label>
       </td>
       <td>
         <div class="row">
          <div >
           <input type="text" class="form-control input-sm text-right" id="balanceAmount{{trIndex}}" ng-model="objTranslationItem.balanceAmount" name="balanceAmount{{trIndex}}"
            validation="numeric|required"  step="0.01" ng-keyup="totalCalc()" disabled="disabled"
            friendly-name="{{ 'Row' + $index + '(Balance Amount )'}}">
          </div>
         </div>
        </td>
        <td>
         <div class="row">
          <div >
           <input type="text" class="form-control input-sm text-right" id="balanceToKeptAmount{{trIndex}}" ng-model="objTranslationItem.balanceToKeptAmount" name="balanceToKeptAmountt{{trIndex}}"
            validation="numeric|required"  step="0.01" 
            friendly-name="{{ 'Row' + $index + '(Balance To Be Kept Amount )'}}">
          </div>
         </div>
        </td>
        <td  class="width_20">
         <div class="row">
          <div class="col-xs-12">
         <input type="text" class="form-control input-sm" name="remarks{{trIndex}}" id="remarks{{trIndex}}"  ng-model="objTranslationItem.remarks" />
         <textarea name="remarks{{trIndex}}" id="remarks{{trIndex}}"  ng-model="objTranslationItem.remarks" rows="2"
									style="width: 218px; height: 83px;"	class="form-control"></textarea>
         </div>
         </div>
       </td> -->
        <!-- <td class="width_20">
        <span>
            <i class="fa fa-check-circle-o font-size-12p" data-ng-click="approve(objTranslationItem)"></i>
             <button class="btn btn-dark btn-sm" type="button" data-ng-click="approve(objTranslationItem)">
            Approve
          </button>
        </span>
        <span>
            <i class="fa fa-check-circle font-size-12p" data-ng-click="partialApprove(objTranslationItem)"></i>
            <button class="btn btn-info btn-sm" type="button" data-ng-click="partialApprove(objTranslationItem)">
            Partial Approve
          </button>
        </span>
        </td> -->
      </tr>
     </tbody>
    </table>
    <br><br>
    <!--  <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">      
     
     </thead>
     <tbody class="dataTables-Main-Body">
     <td class="width_20"></td>
     <td class="width_17"></td>
     <td class="width_8"></td>
     <td class="width_8"></td>    
     <td class="width_8">Approved Total</td>
     <td class="width_10">
     <div class="row">
        <div class="col-xs-12">
           <input type="text" class="form-control input-sm text-right" ng-model="provisionalAllocation.approvedTcAmtTotal" readonly
              name="approvedTcAmtTotal" placeholder="0.0">
   </div> 
  </div>       
     </td>
      <td class="width_10">
     <div class="row">
        <div class="col-xs-12">
           <input type="text" class="form-control input-sm text-right" ng-model="provisionalAllocation.approvedBcAmtTotal" readonly
              name="approvedBcAmtTotal" placeholder="0.0">
   </div> 
  </div>       
     </td>
     <td class="width_5"></td>
     <td class="width_8"></td>
     <td class="width_20"></td>
     </tbody>
     </table> -->
     </div>
				<!-- <div class="col-sm-12 col-md-12">
					<div class="form-group">
						<label class="col-md-4 control-label">CC</label>
						<div class="col-md-6">
							<textarea class="input-sm form-control" rows="2" style="resize:none;" data-ng-model="reject.cc"></textarea>
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-4 control-label">Remarks <span style="color:red;">*</span></label>
						<div class="col-md-6">
							<textarea class="input-sm form-control" rows="4" style="resize:none;" data-ng-model="reject.remarks"></textarea>
						</div>
					</div>
				</div> -->
			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">

						<button class="btn btn-success" type="button"
							ng-click="checkDuplicate()">
							<i class="fa fa-save"></i> Yes
						</button>

						<button class="btn btn-danger" ng-click="cancelPopup1()"
							type="button">
							<i class="fa fa-close"></i> No
						</button>
					</div>
				</div>
			</div>
		</form>
	</div>
</div>