<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<security:authentication var="user" property="principal" />
<head>
<style>
.main_head{
background-color: #7E7EB8 !important;
color: white;
padding: 10px 15px;
border-bottom: 1px solid transparent;
border-radius: 2px 2px 0 0;
}
.data-table {
margin-bottom: 7px !important;
}
</style>
</head>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
	       <form class="form-horizontal" name="profitLossSearchForm">
		        <div class="row">
			     
						<div class="col-sm-12 col-md-4 col-lg-4">
						 <fieldset>
								<div class="form-group">
										<label class="col-md-5 control-label"> Year
										</label>
										<div class="col-md-7">
											
											 <select id="txtYear" multiple="multiple" name="multiselect[]" ng-model="pl.objGroupCodes"
											 ng-options="option.id as option.text for option in yearList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in yearList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
								</div>
								
								<div class="form-group ">
										<label class="col-md-5 control-label">
											 Based On <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<div class="radio radio-inline" style="padding-left: 0px;">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" name="chk"
													ng_model="pl.checkmw" value="Month">
													<i></i> Month
												</label>
											</div>
											<!-- <div class="radio  radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" name="chk"
													ng_model="pl.checkmw" value="Week"
													> <i></i> Week
												</label>
											</div> -->
										</div>
									</div>
									
											<div class="form-group">
										<label class="col-md-5 control-label"> Company
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											
											 <select id="txtCompanyCode" multiple="multiple" name="multiselect[]" ng-model="companyCodes"
											 ng-options="option.id as option.text for option in companyList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in companyList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
						
							</fieldset>
						
								
						</div>
						
						
						
			        	 <div class="col-sm-12 col-md-4 col-lg-4">
			        	 
			        	 
			        	 <fieldset>
								<div class="form-group" ng-show="pl.checkmw=='Month'">
								
										<label for="inputPassword" class="control-label col-md-5">Month
										</label>
									<div class="col-md-7">
											
											 <select id="txtmonth" multiple="multiple" name="multiselect[]" ng-model="pl.monthobj"
											 ng-options="option.id as option.text for option in monthList" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in monthList" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
								</div>
								</fieldset>
			        	
							<fieldset>
							
							<!-- <div class="form-group">
										<label class="col-md-5 control-label"> Week
											
										</label>
										<div class="col-md-7">
											<selectivity list="weeklist" ng-model="pl.week"
					             property="pl.week" id="week"  object="week"  name="week"
					              friendly-name="Company" form-name="profitLossSearchForm"></selectivity>
										</div>
									</div> -->
									
										<!-- <div class="form-group" ng-show="pl.checkmw=='Week'">
										<label class="col-md-5 control-label" > Week
											<span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											
											 <select id="txtweek" multiple="multiple" name="multiselect[]" ng-model="pl.weekobj"
											 ng-options="option.id as option.text for option in weeklist" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in weeklist" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div> -->
									
									
								
							</fieldset>
							
							<fieldset>
							
							<div class="form-group">
										<label class="col-md-5 control-label"> Sector
											
										</label>
										<div class="col-md-7">
											
											 <select id="textsector" multiple="multiple" name="multiselect[]" ng-model="pl.sectorobj"
											 ng-options="option.id as option.text for option in sectorlist" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in sectorlist" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
									
									
								
							</fieldset>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">Vessel
										</label>
										<div class="col-md-7">
												<selectivity list="companyGroupList" ng-model="pl.vesselcode"
					             property="pl.vesselcode" id="vesselcode"  object="vesselcode"  name="vesselcode"
					              friendly-name="Company" form-name="profitLossSearchForm"></selectivity>
										</div>
								</div>
								
							</fieldset>
							
							<fieldset>
								<div class="form-group">
								<label for="inputPassword" class="control-label col-md-5">Voyage
										</label>
										<div class="col-md-7">
											
											 <!-- <select id="textvoyage" multiple="multiple" name="multiselect[]" ng-model="pl.voyobj"
											 ng-options="option.id as option.text for option in voyagelist" data-dropdownmultiselect>    
											   <option data-ng-repeat="option in voyagelist" value="{{getOptionId(option)}}" 
											   ng-selected="isOptionSelected(option)" data-ng-bind-template="{{option.text}}"></option>
											</select> -->
											
											<select ng-model="pl.voyobj" multiple="multiple" id="textvoyage"
										name="textvoyage"
										ng-options="option.id as option.text for option in voyagelist"></select>
										</div>
								</div>
								
							</fieldset>
						</div>
					</div>				
	        	
	        	<a id="PLExport" stype="display:none"
						href="filePath/ProfitAndLoss_Statement.xls"
						download="ProfitAndLoss_Statement.xls"></a>
				<a id="PLCumulative" stype="display:none"
						href="filePath/ProfitAndLoss_Statement_Cumulative.xls"
						download="ProfitAndLoss_Statement_Cumulative.xls"></a>
						
							<a id="PLExportcomp" stype="display:none"
						href="filePath/ProfitAndLoss_Statement_Based_on_Voyage_Completion.xls"
						download="ProfitAndLoss_Statement_Based_on_Voyage_Completion.xls"></a>
		        <div class="form-actions">
		         <div class="row">
		          <div class="col-md-12 ">
		         <%--  <security:authorize access="hasRole('${form_code}_${view}')">
		           <button class="btn btn-success" ng-click="viewProfitLossNew()">
		            <i class="fa fa-search"></i>View Report
		           </button>
		           </security:authorize> --%>
		              <button class="btn btn-primary" ng-click="viewPLExcel()">
            			<i class="fa fa-search"></i>View SEC wise Completion
           				</button>
		           <security:authorize access="hasRole('${form_code}_${export}')">
		            <button class="btn btn-primary" ng-click="exportPLExcel()">
            			<i class="fa fa-search"></i>Export Excel SEC wise
           				</button>
           				</security:authorize>
           				 <security:authorize access="hasRole('${form_code}_${export}')">
		            <button class="btn btn-primary" ng-click="exportPLExcelvoyagewise()">
            			<i class="fa fa-search"></i>Export Excel VYE wise
           				</button>
           				</security:authorize>
           				 <security:authorize access="hasRole('${form_code}_${export}')">
		            <button class="btn btn-primary" ng-click="exportPLExcelvoyagewisecomp()">
            			<i class="fa fa-search"></i>Excel Export VYE wise based on Completion DT

           				</button>
           				</security:authorize>
           				  <security:authorize access="hasRole('${form_code}_${export}')">
		            <button class="btn btn-primary" ng-click="exportPLsectorcompExcel()">
            			<i class="fa fa-search"></i>Export Excel SEC wise based on Completion DT
           				</button>
           				</security:authorize>
           				
           				<security:authorize access="hasRole('${form_code}_${export}')">
		            <button class="btn btn-primary" ng-click="exportPLsectorcompExcelCumulative()">
            			<i class="fa fa-search"></i>Export Report Cumulative by SEC wise Completion DT
           				</button>
           				</security:authorize>
           				<button class="btn btn-primary" ng-click="approvedt()">
            			<i class="fa fa-search"></i>Approve date
           				</button>
		           <button class="btn btn-info" type="reset" class="btn btn-success" ng-click="resetData()">
		            <i class="fa fa-undo"></i>Reset
		           </button>
		            
		          </div>
		         </div>
		        </div>
	
	
<div ng-if="sectorview">
 <div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="volumeList" >
  <%@include file="/views/layout/profitlossviewheader.jsp"%>
	<div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
         	                                 <th class="sorting width_12" st-sort="company">SECTORS</th>
         	                                 <th class="text-center"
											ng-repeat="objsector in headers track by $index">{{objsector}}</th>
											<th>Total</th>
         	                                  </tr>
         	                                  
     </thead>
         <tr>
         	                                 <th class="sorting width_12" st-sort="company" style="font-weight: normal;">Volume (TEUs)
</th>
<th class="text-center" ng-repeat="hea in headers track by $index">
<span ng-if="volumeList[0][hea]==null || volumeList[0][hea]==''">-</span>
<span ng-if="volumeList[0][hea]!=null && volumeList[0][hea]!=''">{{ volumeList[0][hea] }}</span>

</th>

 <th class="text-center">
   {{ volumeList[0].total}}
</th>
         	                                  </tr>
         	                                      <tr>
         	                                 <th class="sorting width_12" st-sort="company" style="font-weight: normal;">Number of own voyages
         	                                 <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="volumeList[1][hea]==null || volumeList[1][hea]==''">-</span>
<span ng-if="volumeList[1][hea]!=null && volumeList[1][hea]!=''">{{ volumeList[1][hea] }}</span>
</th>
<th class="text-center">
   {{ volumeList[1].total}}
</th>

</th>
         	                                  </tr>
         	                                      <tr>
         	                                 <th class="sorting width_12" st-sort="company" style="font-weight: normal;">Number of 3rd party voyages

</th>
<th class="text-center" ng-repeat="hea in headers track by $index">

<span ng-if="volumeList[2][hea]==null || volumeList[2][hea]==''">-</span>
<span ng-if="volumeList[2][hea]!=null && volumeList[2][hea]!=''">{{ volumeList[2][hea] }}</span>
</th>
<th class="text-center">
   {{ volumeList[2].total}}
</th>
         	                                  </tr>
         	                                  
         	                                  <tr><th style="color:'white'"><b>INCOME</b></th></tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Freight Income</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="incomeList[0][hea]==null || incomeList[0][hea]==''">-</span>
<span ng-if="incomeList[0][hea]!=null && incomeList[0][hea]!=''">{{ incomeList[0][hea] }}</span>
</th>
<th class="text-center">
   {{ incomeList[0].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Agency Income</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">

-
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Other Income</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="incomeList[1][hea]==null || incomeList[1][hea]==''">-</span>
<span ng-if="incomeList[1][hea]!=null && incomeList[1][hea]!=''">{{ incomeList[1][hea] }}</span>
</th>
<th class="text-center">
   {{ incomeList[1].total}} 
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">THC Income</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="incomeList[2][hea]==null || incomeList[2][hea]==''">-</span>
<span ng-if="incomeList[2][hea]!=null && incomeList[2][hea]!=''">{{ incomeList[2][hea] }}</span>
</th>
<th class="text-center">
   {{ incomeList[2].total}}
</th>
         	                                  </tr>
         	                                  
         	                                  <tr>
         	                                  <th><b>Total Income</b></th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="totalIncome[0][hea]==null || totalIncome[0][hea]==''">-</span>
<span ng-if="totalIncome[0][hea]!=null && totalIncome[0][hea]!=''">{{ totalIncome[0][hea] }}</span>
</th>
<th class="text-center">
   {{ totalIncome[0].total}}
</th>
         	                                  </tr>
         	                                  <tr><th><b>EXPENSES</b></th></tr>
         	                                  
         	                                  
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Agency Fees</th>
         	                                   <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[0][hea]==null || expenseList[0][hea]==''">-</span>
<span ng-if="expenseList[0][hea]!=null && expenseList[0][hea]!=''">{{ expenseList[0][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[0].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Bunkers</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[1][hea]==null || expenseList[1][hea]==''">-</span>
<span ng-if="expenseList[1][hea]!=null && expenseList[1][hea]!=''">{{ expenseList[1][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[1].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Charter Hire</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[2][hea]==null || expenseList[2][hea]==''">-</span>
<span ng-if="expenseList[2][hea]!=null && expenseList[2][hea]!=''">{{ expenseList[2][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[2].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Insurance</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[3][hea]==null || expenseList[3][hea]==''">-</span>
<span ng-if="expenseList[3][hea]!=null && expenseList[3][hea]!=''">{{ expenseList[3][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[3].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">JV Share</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[4][hea]==null || expenseList[4][hea]==''">-</span>
<span ng-if="expenseList[4][hea]!=null && expenseList[4][hea]!=''">{{ expenseList[4][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[4].total}}
</th>
         	                                  </tr>
         	                                  
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Other Expenses - Misc Exp</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[5][hea]==null || expenseList[5][hea]==''">-</span>
<span ng-if="expenseList[5][hea]!=null && expenseList[5][hea]!=''">{{ expenseList[5][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[5].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Port Dues</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[6][hea]==null || expenseList[6][hea]==''">-</span>
<span ng-if="expenseList[6][hea]!=null && expenseList[6][hea]!=''">{{ expenseList[6][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[6].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">Slot Hire</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[7][hea]==null || expenseList[7][hea]==''">-</span>
<span ng-if="expenseList[7][hea]!=null && expenseList[7][hea]!=''">{{ expenseList[7][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[7].total}}
</th>
         	                                  </tr>
         	                                  <tr>
         	                                  <th style="font-weight: normal;">THC Expense</th>
         	                                  <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="expenseList[8][hea]==null || expenseList[8][hea]==''">-</span>
<span ng-if="expenseList[8][hea]!=null && expenseList[8][hea]!=''">{{ expenseList[8][hea] }}</span>
</th>
<th class="text-center">
   {{ expenseList[8].total}}
</th>
         	                                  </tr>
         	                                  
         	                                  
         	                                   <tr>
         	                                   <th><b>Total Expenses</b></th>
         	                                   <th class="text-center" ng-repeat="hea in headers track by $index">


<span ng-if="totalExpense[0][hea]==null || totalExpense[0][hea]==''">-</span>
<span ng-if="totalExpense[0][hea]!=null && totalExpense[0][hea]!=''">{{ totalExpense[0][hea] }}</span>
</th>
<th class="text-center">
   {{ totalExpense[0].total}}
</th>

         	                                   </tr>
         	                                   <tr></tr>
         	                                   <tr ng-repeat="hea in monthwise track by $index">
         	                                   <th style="font-weight: normal;">
         	                                   {{hea.monthYear}}
         	                                   </th>
         	                                   <th class="text-center" ng-repeat="hea1 in headers track by $index">        	                            
<span ng-if="hea[hea1]==null || hea[hea1]==''">-</span>
<span ng-if="hea[hea1]!=null && hea[hea1]!=''">{{ hea[hea1] }}</span>
         	                                   </th>
         	                                   <th>
         	                                   {{ hea.total}}
         	                                   </th>
         	                                   </tr>
         	                                   
         	                                   <tr>
         	                                   <th style="font-weight: normal;">Prior Period Adjustments</th>
         	                                   <th class="text-center" ng-repeat="pri in headers track by $index">
         	                                   
<span ng-if="priorDetails[0][pri]==null || priorDetails[0][pri]==''">-</span>
<span ng-if="priorDetails[0][pri]!=null && priorDetails[0][pri]!=''">{{ priorDetails[0][pri] }}</span>
         	                                   </th>
         	                                   <th>
         	                                   {{ priorDetails[0].total }}
         	                                   </th>
         	                                   </tr>
         	                                   
         	                                   <tr>
         	                                   <th>Total</th>
         	                                   <th class="text-center" ng-repeat="fin in headers track by $index">
         	                                   
<span ng-if="viewFinalTotal[0][fin]==null || viewFinalTotal[0][fin]==''">-</span>
<span ng-if="viewFinalTotal[0][fin]!=null && viewFinalTotal[0][fin]!=''">{{ viewFinalTotal[0][fin] }}</span>
         	                                   </th>
         	                                   <th>
         	                                   {{ viewFinalTotal[0].total }}
         	                                   </th>
         	                                   </tr>
         	                                  
<!--      <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objrev in displayedCollection">
                                            
											<td >{{objrev.voyage_id}}</td>
											<td >{{objrev.pol}}</td>
											<td >{{objrev.pod}}</td>
											<td >{{objrev.sailing_dt}}</td>
											<td >{{objrev.sumrev}}</td>
											<td >{{objrev.pod_eta}}</td>
											<td >{{objrev.cy_duration_in_days}}</td>
											<td >{{objrev.duration_in_days}}</td>
											<td >{{objrev.sumcyrev}}</td>
											<td >{{objrev.sumcyunbill}}</td>
											<td >{{objrev.sumnyrev}}</td>
											<td >{{objrev.nyunbill}}</td>
											<td >{{objrev.voyage_completion_dt}}</td>
											
											  
      </tr>
      <tr x-ng-show="showEmptyLabel">
       <td colspan="6" class="text-center">No Records Found</td>
      </tr>
     </tbody> -->
    </table>
   </div>
 <%--   <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer> --%>
  </div>
</div>	       
  
		       
	</div>	       
		       
		       
		       
		       
		       
		       
		       
	    	</form>
	    </div> <!-- /panel-body -->
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   


