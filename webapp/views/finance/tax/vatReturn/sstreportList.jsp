<style>
.brk{
width:120px;
     display:block;
    word-break:break-all;
}
.body {
    background-color: #00ff00;
}
</style>

<%@ taglib prefix="security"
 uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
    	<input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" novalidate name="vatForm">

    <div class="row ">
    <br>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-3 ">
							<div class="form-group">
								<label class="col-md-4 control-label"> Type 
								</label>
								<div class="col-md-6">
									<selectivity list="typeList"
										property="vatReturn.type" id="type"
										object="tempDropDownObj"></selectivity>

								</div>
							</div>
						</div>
						
							<div class="col-sm-3 ">
							<div class="form-group">
								<label class="col-md-4 control-label"> Company 
								</label>
								<div class="col-md-6">
									<selectivity list="companyList"
										property="vatReturn.company" id="type"
										object="tempDropDownObj"></selectivity>

								</div>
							</div>
						</div>
						
						<div class="col-sm-3 " ng-if="vatReturn.type == 1">
							<div class="form-group">
								<label class="col-md-4 control-label"> Month 
								</label>
								<div class="col-md-6">
									<selectivity list="monthList"
										property="vatReturn.month" id="month"
										object="tempDropDownObj"></selectivity>

								</div>
							</div>
						</div>
						
						<div class="col-sm-3 "  ng-if="vatReturn.type == 1">
							<div class="form-group">
								<label class="col-md-4 control-label"> Year 
								</label>
								<div class="col-md-6">
									<selectivity list="yearList"
										property="vatReturn.year" id="year"
										object="tempDropDownObj"></selectivity>

								</div>
							</div>
						</div>
						
						<div class="col-sm-3 "  ng-if="vatReturn.type == 2">
							<div class="form-group ">
								<label class="col-md-5 control-label">From Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date">
										<!-- <input type="text" class="form-control " name="fromDate"
											id="fromDate" ng-model="vatReturn.fromDate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span> -->
										
										<ng-bs3-datepicker
												data-ng-model="vatReturn.fromDate"
												id="fromDate" name="fromDate"
												form-name="vatForm"
												friendly-name="From Date" validation="required" />
									</div>
								</div>
							</div>
						</div>
						
						
						<div class="col-sm-3 " ng-if="vatReturn.type == 2">
							<div class="form-group ">
								<label class="col-md-5 control-label">To Date</label>
								<div class="col-md-7">
<!-- 									<div class="input-group input-append date" > -->
<!-- 										<input type="text" class="form-control " name="toDate" -->
<!-- 											id="toDate" ng-model="vatReturn.toDate" -->
<!-- 											placeholder='dd/mm/yyyy' /> <span -->
<!-- 											class="input-group-addon add-on"> <span -->
<!-- 											class="glyphicon glyphicon-calendar"></span> -->
<!-- 										</span> -->
<!-- 									</div> -->

										<ng-bs3-datepicker
												data-ng-model="vatReturn.toDate"
												id="toDate" name="toDate"
												form-name="vatForm"
												friendly-name="To Date" validation="required" />
								</div>
							</div>
						</div>
						
					</div>
				</div>
  
			<div class="form-actions">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
							
							
							<button class="btn btn-primary" type="submit"
								ng-click="vatReturnExcel()">
								<i class="fa fa-search"></i>Export Excel
							</button>
							
							<a id="vatExcel" href="" download=""></a>
							
<!-- 							<button class="btn btn-primary" type="submit" -->
<!-- 								ng-click="vatReturnPdf()"> -->
<!-- 								<i class="fa fa-search"></i>Export PDF -->
<!-- 							</button> -->
							
							
						<button class="btn btn-info" type="reset" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>
					</div>
				</div>
			</div>
<!--     <div ng-if = "viewSummary1"> <div class="panel-body" st-table="displayedCollection" st-safe-src="rowCollection"> -->
<!--    <div class="table-responsive "> -->
<!--     <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"> -->
<!--      <thead class="dataTables-Main-Head"> -->
<!--       <tr role="row"> -->
<!-- 							 <th class=" width_5">Week</th> -->
<!-- 							 <th class=" width_5 text-center">Number Of CN</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of CN</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of Rebilled</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of GainorLoss</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of CN Amount for THC Billing Error</th> -->
<!-- 								<th class=" width_5 text-center">Sum Of CN Amount for DF/Swap Billing Error (USD)</th> -->
<!-- 						</tr> -->
          
<!--        </thead> -->
      
<!--        <tbody class="tr-tbody"  data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
<!-- 								ng-repeat="(trIndex, objTranslationItem) in displayedCollection"> -->
<!--         <tr ng-show="objTranslationItem.week=='Total'"> -->
<!-- 								<td class = "body">  {{objTranslationItem.week}}</td> -->
<!-- 								<td class = "text-right body">  {{objTranslationItem.numOfCN}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.sumOfCN}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.sumOfRebill}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.sumOfGRL}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.thc}}</td> -->
<!-- 								<td class="text-right body">{{objTranslationItem.df}}</td></tr> -->
								
<!-- 								  <tr ng-hide="objTranslationItem.week=='Total'"> -->
<!-- 								<td >{{objTranslationItem.week}}</td> -->
<!-- 								<td class = "text-right">  {{objTranslationItem.numOfCN}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.sumOfCN}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.sumOfRebill}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.sumOfGRL}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.thc}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.df}}</td></tr> -->
							
							
<!--             </tbody>  -->
<!--      </table> -->
   
<!--     </div> -->
<!--    <footer class="panel-footer"> -->
<%--     	<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
<!--    </footer> -->
<!--   </div> -->
<!--   </div> -->

  
<!--   <div ng-if = "viewDetails1" class="panel panel-default panel-default-list" -->
<!-- 		st-table="displayedCollection" st-safe-src="rowCollection"> -->
<%-- 		<%-- <div --%>
<%-- 			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> --%>
<%-- 			 <%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%> --%>
<%-- 		</div> --%> 
<!-- 		<div class="panel-body float-left padding-0" style="width:100%;"> -->
<!-- 			<div class="table-responsive "> -->
<!-- 				<table class="table table-striped table-hover dataTable no-footer"> -->
<!-- 					<thead class="dataTables-Main-Head"> -->
<!-- 							<tr role="row"> -->
<!-- 								<th class=" width_9">Year</th> -->
<!-- 								<th class=" width_12">Week</th> -->
<!-- 								<th class=" width_9">Creditnote No</th> -->
<!-- 								<th class=" width_9">Invoice No</th> -->
<!-- 								<th class=" width_9">Company Name</th> -->
<!-- 								<th class=" width_12">Invoice Date</th> -->
<!-- 								<th class=" width_9">Vessel</th> -->
<!-- 								<th class=" width_9">Voyage</th> -->
<!-- 								<th class=" width_9">POL</th> -->
<!-- 								<th class=" width_9">POD</th> -->
<!-- 								<th class=" width_9">Creditnote Amt</th> -->
<!-- 								<th class=" width_9">Rebill invoice No</th> -->
<!-- 								<th class=" width_9">Rebilled Amount</th> -->
<!-- 								<th class=" width_9">Gain/Loss</th> -->
<!-- 								<th class=" width_9">Reason For Creditnote</th> -->
<!-- 								<th class=" width_9">CN Amount for THC Billing Error</th> -->
<!-- 								<th class=" width_9">CN Amount for DF/Swap Billing Error (USD)</th> -->
<!-- 								<th class=" width_9">Person Applied For CN</th> -->
<!-- 								<th class=" width_9">Status</th> -->
								
<!-- 							</tr> -->
<!-- 						</thead> --> 
<!-- 					<tbody class="dataTables-Main-Body"> -->
<!-- 							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
<!-- 								ng-repeat="(trIndex, objTranslationItem) in displayedCollection"> -->
								
<!-- 								<td class = "brk">{{objTranslationItem.week}}</td> -->
<!-- 								<td >{{objTranslationItem.creditnoteNo}}</td> -->
<!-- 								<td >{{objTranslationItem.invoiceNo}}</td> -->
<!-- 								<td >{{objTranslationItem.cmpyName}}</td> -->
<!-- 								<td class = "brk">{{objTranslationItem.invoiceDt}}</td> -->
<!-- 								<td >{{objTranslationItem.vessel}}</td> -->
<!-- 								<td class = "brk">{{objTranslationItem.voyage}}</td> -->
<!-- 								<td >{{objTranslationItem.pol}}</td> -->
<!-- 								<td >{{objTranslationItem.pod}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.creditnoteAmt}}</td> -->
<!-- 								<td >{{objTranslationItem.rebilledInv}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.rebilledAmt}}</td> -->
<!-- 								<td class="text-right">{{objTranslationItem.gainorloss}}</td> -->
<!-- 								<td class = "brk">{{objTranslationItem.narration}}</td>		 -->
<!-- 								<td >{{objTranslationItem.thc}}</td> -->
<!-- 								<td >{{objTranslationItem.df}}</td> -->
<!-- 								<td >{{objTranslationItem.createdBy}}</td> -->
<!-- 								<td >{{objTranslationItem.status}}</td>				 -->
<!-- 							</tr> -->
<!-- 						</tbody> -->
<!-- 				</table> -->
<!-- 			</div> -->
<!-- 			<footer class="panel-footer panel-footer-list"> -->
<%-- 				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%>
<!-- 			</footer> -->
<!-- 		</div> -->
<!-- 	</div> -->
	
			
  
  </form>
  </div>
</div>
</div>
