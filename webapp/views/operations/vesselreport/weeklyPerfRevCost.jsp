<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Weekly Performance Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" name="agencyTariffAddForm" role="form">
			<div  class="LoadingIndicator" style="display:none;">
  <div id="loading-bar-spinner">
  <div class="cg-busy-default-sign">
  <div class="cg-busy-default-spinner">
  <div class="bar1"></div>
  <div class="bar2"></div>
  <div class="bar3"></div>
  <div class="bar4"></div>
  <div class="bar5"></div>
  <div class="bar6"></div>
  <div class="bar7"></div>
  <div class="bar8"></div>
  <div class="bar9"></div>
  <div class="bar10"></div>
  <div class="bar11"></div>
  <div class="bar12"></div>
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
 </div>
			<center><h5 style="color:"#708090">{{weeklyPerformanceReport1.operType| uppercase}} FOR # {{weeklyPerformanceBean.fromDate}} to {{weeklyPerformanceBean.toDate}} </h5></center>
				<div class="panel-body">
			<div class="table-responsive ">
				
				
				<table class="table table-bordered" width="100%" role="grid">
		  	 
					<tr class="active">
					 
						<th colspan=1 class="borderclass">Sl #</th>						 
						<th colspan=4 class="borderclass">Account Head</th>					
						<th colspan=1 class="borderclass">USD Debit</th>
						<th colspan=1 class="borderclass">USD Credit</th>
						<th colspan=1 class="borderclass">Balance</th> 


					</tr>
					<tr ng-repeat-start="(tIndex, objTransrowItem) in weeklyPerformanceBean.mainaccount" style="background-color:#d49f9f">
						<td colspan=1 class="borderclass">{{tIndex+1}}</td>					 
						<td colspan=4 class="borderclass">{{objTransrowItem.accountName}}</td>					 
						<td colspan=1 class="borderclass">{{objTransrowItem.usdDebit}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.usdCredit}}</td>
						 <td colspan=1 class="borderclass">{{objTransrowItem.balance}}</td>						 
					</tr>
					
					 
				 <tr class="active"	> 
 						<th colspan=1 class="borderclass">Voucher Date</th>
						<th colspan=1 class="borderclass">Voucher No</th>
						<th colspan=1 class="borderclass">Description</th>
						<th colspan=1 class="borderclass">Voyage</th>
						<th colspan=1 class="borderclass">Vessel</th>
						<th colspan=1 class="borderclass">USD Debit</th>
						<th colspan=1 class="borderclass">USD Credit</th>
 					<th colspan=1 class="borderclass">Balance</th>

					</tr>
					<tr ng-repeat="(stIndex,objsubaccountItem) in weeklyPerformanceBean.subaccount"
						ng-if="objsubaccountItem.accountNo == objTransrowItem.accountNo">
 						<td class="width_6 borderclass"><span class="tool-tip-span">{{objsubaccountItem.voucherDate}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objsubaccountItem.voucherNo}}</span>
						</td>
						<td class="width_20 borderclass"><span class="tool-tip-span">{{objsubaccountItem.description}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objsubaccountItem.voyageId}}</span></td>
						<td class="width_10 borderclass"><span class="tool-tip-span">{{objsubaccountItem.vesselCode}}</span>
						</td>
						<td class="width_10 borderclass"><span class="tool-tip-span">{{objsubaccountItem.usdDebit}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objsubaccountItem.usdCredit}}</span>
						</td>
							<td class="width_6 borderclass"><span class="tool-tip-span">{{objsubaccountItem.usdDebit-objsubaccountItem.usdCredit}}</span>
						</td>
					</tr>
					
					
 
					<tr ng-repeat-end></tr>
					<tr class="active"	 style="background-color:#fad733"> 
 						<td colspan=5 class="borderclass"><b>TOTAL</b></td>						 
						<td colspan=1 class="borderclass">{{weeklyPerformanceBean.mainaccount|sumByKeyRevCost:'usdDebit'}}</td>
						<td colspan=1 class="borderclass">{{weeklyPerformanceBean.mainaccount|sumByKeyRevCost:'usdCredit'}}</td>
 					<td colspan=1 class="borderclass">{{weeklyPerformanceBean.mainaccount|sumByKeyRevCost:'balance'}}</td>

					</tr>
 				</table>
			</div>
		</div>
				<div class="text-center">
			<button class="btn btn-Info" ng-click="cancel()" type="button">Back</button>
			<button class="btn btn-success" ng-click="excelExport()" type="button">Excel Export</button>
			  <a id="revExcelExport" stype="display:none" href={{revFilePath}} download={{revFileName}}></a>
         <a id="costExcelExport" stype="display:none" href={{costFilePath}} download={{costFileName}}></a>
		</div>
			</form>
			 
		</div>
	</div>
</div>
