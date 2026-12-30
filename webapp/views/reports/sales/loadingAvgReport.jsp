<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="loadingAvgReportForm" role="form">
				<div class="row">						
					 <div class="col-sm-12 col-md-4 col-lg-4">
                      	<div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POL</label>
                          <div class="col-md-7">
                          <select id="pol" multiple="multiple" name="pol"
										ng-model="loadingAvgReport.lpol"
										ng-options="option.id for option in polList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.pol}}"></option>
									</select>
                        <!--  <selectivity list="portList" property="loadingAvgReport.pol" id="pol"   friendly-name="POL" form-name = "loadingAvgReportForm"></selectivity> -->
                         </div>
                        </div>
                        </div>
                        
                        <div class="col-sm-12 col-md-4 col-lg-4">
                       <div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POD</label>
                          <div class="col-md-7">
                          <select id="pod" multiple="multiple" name="pod"
										ng-model="loadingAvgReport.lpod"
										ng-options="option.id for option in podList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in podList"
											value="{{getpodId(option)}}"
											data-ng-bind-template="{{option.pod}}"></option>
									</select>
                        <!--  <selectivity list="portList" property="loadingAvgReport.pod" id="pod"   friendly-name="POD" form-name = "loadingAvgReportForm"></selectivity> -->
                         </div>
                        </div>
                        
                        </div>
                        
                        <div class="col-sm-12 col-md-4 col-lg-4">
                       <div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">FPOD</label>
                          <div class="col-md-7">
                          <select id="fpod" multiple="multiple" name="fpod"
										ng-model="loadingAvgReport.lfpod"
										ng-options="option.id for option in potList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in potList"
											value="{{getfpodId(option)}}"
											data-ng-bind-template="{{option.fpod}}"></option>
											</select>
                         </div>
                        </div>
                        </div>
              </div>
                     <div class="row">	
                     <div class="col-sm-12 col-md-4 col-lg-4">
                       <div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POL ISO</label>
                          <div class="col-md-7">
                           <select id="polISO" multiple="multiple" name="polISO"
										ng-model="loadingAvgReport.lpolISO"
										ng-options="option.id for option in portISOList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portISOList"
											value="{{getpolISO(option)}}"
											data-ng-bind-template="{{option.polISO}}"></option>
											</select>
<!--                          <selectivity list="portISOList" property="loadingAvgReport.polISO" id="polIso"   friendly-name="POL ISO" form-name = "loadingAvgReportForm"></selectivity>
 -->                         </div>
                        </div>
                        </div>
                     <div class="col-sm-12 col-md-4 col-lg-4">
                     <div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">POD ISO</label>
                          <div class="col-md-7">
                           <select id="podISO" multiple="multiple" name="podISO"
										ng-model="loadingAvgReport.lpodISO"
										ng-options="option.id for option in portISOList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portISOList"
											value="{{getpodISO(option)}}"
											data-ng-bind-template="{{option.podISO}}"></option>
											</select>
<!--                          <selectivity list="portISOList" property="loadingAvgReport.podISO" id="podIso"   friendly-name="POd ISO" form-name = "loadingAvgReportForm"></selectivity>
 -->                         </div>
                        </div>
                     </div>
                     <div class="col-sm-12 col-md-4 col-lg-4">
                     <div class="form-group form-group-label-left">
                         <label class="col-md-4 col-md-offset-1 control-label">FPOD ISO</label>
                          <div class="col-md-7">
                         <selectivity list="portISOList" property="loadingAvgReport.fpodISO" id="fpodIso"   friendly-name="FPOd ISO" form-name = "loadingAvgReportForm"></selectivity>
                         </div>
                        </div>
                     </div>
                     </div>
                   <div class="row">
                      <div class="col-sm-12 col-md-4 col-lg-4">
                     <div class="form-group form-group-label-left">
                        <label class="col-md-4 col-md-offset-1 control-label">Service</label>
                        <div class="col-md-7">
                        <select id="sectorId" multiple="multiple" name="sectorId"
										ng-model="loadingAvgReport.lsector"
										ng-options="option.id for option in serviceList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in serviceList"
											value="{{getsectorId(option)}}"
											data-ng-bind-template="{{option.sectorId}}"></option></select>
                         <!-- <selectivity list="serviceList" ng-model="loadingAvgReport.sectorId"
             property="loadingAvgReport.sectorId" id="sectorId"  object="sectorId"  name="sectorId"
             validation="required" friendly-name="Service" form-name = "loadingAvgReportForm">
             </selectivity> -->
                       </div>
                       </div>
                       </div>
                      <div class="col-sm-12 col-md-4 col-lg-4">
                     <div class="form-group form-group-label-left">
                        <label class="col-md-4 col-md-offset-1 control-label">Slot</label>
                        <div class="col-md-7">
                         <select id="slot" multiple="multiple" name="slot"
										ng-model="loadingAvgReport.lslot"
										ng-options="option.text for option in slotList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in slotList"
											value="{{getslotId(option)}}"
											data-ng-bind-template="{{option.slot}}"></option>
									</select>
                         <!-- <selectivity list="slotList" property="loadingAvgReport.slot" id="slot" friendly-name="Slot" form-name="loadingAvgReportForm"></selectivity> -->
                       </div>
                       </div>
                       </div>
                        <div class="col-sm-12 col-md-4 col-lg-4">
                     <div class="form-group form-group-label-left">
                        <label class="col-md-4 col-md-offset-1 control-label">Sub Slot</label>
                        <div class="col-md-7">
                        <selectivity list="subSlotList" property="loadingAvgReport.subSlot" id="subSlot" friendly-name="Sub Slot" form-name="loadingAvgReportForm"></selectivity>
                       </div>
                       </div>
                       </div>
                       </div>
                       
                       <div class="row">
                     <div class="col-sm-12 col-md-4 col-lg-4">
                       <div class="form-group">
                        <label  class="control-label col-md-5">From Date </label>
                        <div class="col-md-7">
                         <div class="input-group input-append date" id="tb_fromDate">
                          <input type="text" class="form-control input-sm"
                           placeholder="dd/mm/yyyy" ng-model="loadingAvgReport.fromDate"
                           name="fromDate" id="fromDate"> <span
                           class="input-group-addon add-on"> <span
                           class="glyphicon glyphicon-calendar"></span>
                          </span>
                         </div>
                        </div>
                       </div>
                       </div>
                      
                     <div class="col-sm-12 col-md-4 col-lg-4">
                       <div class="form-group">
                        <label  class="control-label col-md-5">To
                         Date </label>
                        <div class="col-md-7">
                         <div class="input-group input-append date" id="tb_toDate">
                          <input type="text" class="form-control input-sm"
                           placeholder="dd/mm/yyyy" ng-model="loadingAvgReport.toDate"
                           name="toDate" id="toDate"> <span
                           class="input-group-addon add-on"> <span
                           class="glyphicon glyphicon-calendar"></span>
                          </span>
                         </div>
                        </div>
                       </div>
                       </div>
                       </div>
                       <br>
                        <div class="row">
					    <div class="col-sm-12 col-md-12 col-lg-12" style="font-size: 14px;margin-left: 25px; padding: 0; color: red;">
					    *From Date is implemented for Weekly Report only<br>
					    *From and To Date is not given -> Report will be for the last 8 weeks.<br> 
					    *To Date is considered as today's date if empty.<br>
					    </div>
					    </div>
                       
                       </form>
                       
   <div class="form-actions">
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
        <security:authorize access="hasRole('${form_code}_${view}')">
       <button class="btn btn-success" type="submit" ng-click="viewMonthReport()">
                <i class="fa fa-search"></i>6 Months Average Report 
             </button>
                            <button class="btn btn-success" type="submit" ng-click="viewWeekReport()">
                               <i class="fa fa-search"></i>Weekly Average Report
                            </button>
             </security:authorize>
             <a id="monthlyExcelLink" stype="display:none" href="filePath/Loading_AVG_Monthly_Report.xlsx" download="Loading_AVG_Monthly_Report.xlsx"></a> 
             <a id="weeklyExcelLink"  stype="display:none" href="filePath/Loading_AVG_Weekly_Report.xlsx" download="Loading_AVG_Weekly_Report.xlsx"></a>
             <a id="weeklySplitUpExcelLink"  stype="display:none" href="filePath/Loading_AVG_Weekly_Split_Up_Report.xlsx" download="Loading_AVG_Weekly_Split_Up_Report.xlsx"></a>
         <security:authorize access="hasRole('${form_code}_${export}')">
          <button class="btn btn-primary" ng-click="monthlyExcelExport()">6 Months Avg Export Excel</button>
         </security:authorize>
         <security:authorize access="hasRole('${form_code}_${export}')">
          <button class="btn btn-primary" ng-click="weeklyExcelExport()">Weekly Avg Export Excel</button>
         </security:authorize>
          <security:authorize access="hasRole('${form_code}_${export}')">
          <button class="btn btn-primary" ng-click="weeklySplitUpExcelExport()">Weekly Split Up Export Excel</button>
         </security:authorize>
           <button class="btn btn-info"  type="reset" ng-click="reset()">
        <i class="fa fa-undo"></i> Reset
       </button>
      </div>
     </div>
    </div> <br>
    
   
    <div class="panel panel-default panel-default-list"
  st-table="displayedCollection" st-safe-src="rowCollection" ng-if="monthlyAvgListList.monthList.length>0">
   <div class="panel-body float-left padding-0" style="Width:100%;">
    <div class="table-responsive ">
     <table class="table table-striped table-hover dataTable no-footer" width="100%">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="width_20" st-sort="voyageNo">Customer</th>
        <th class="width_8" ng-repeat=" month in monthlyAvgListList.monthList" >
        {{month  | uppercase}}
        </th>
        
       </tr>
      </thead>
      <!-- <tbody class="dataTables-Main-Body" ng-repeat="(key,value) in monthlyAvgListList.loadingAvgReportBeanList ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="">{{key}}</td>
        <td class="text-right" ng-repeat="obj in value track by $index"><span ng-if="$index<listSize-1">{{obj}}</span> <span ng-if="$index==listSize-1">{{obj|number:2}}</span></td>
       
                           
                          
       </tr>
      </tbody> -->
      
       <tbody class="dataTables-Main-Body" ng-if="!isWeek" >
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat=" obj in displayedCollection | orderBy:'-mon6'">
        <td class="">{{obj.customerName}}</td>
         <td class="text-right">{{obj.mon1}}</td>
         <td class="text-right">{{obj.mon2}}</td>
         <td class="text-right">{{obj.mon3}}</td>
         <td class="text-right">{{obj.mon4}}</td>
         <td class="text-right">{{obj.mon5}}</td>
         <td class="text-right">{{obj.mon6}}</td>
        
         <td class="text-right">{{obj.totalTeus}}</td>  
         <td class="text-right">{{obj.totWeight|number:3}}</td>  
          <td class="text-right">{{obj.totalWeight|number:2}}</td>   
          <td class="text-right">{{obj.avgWeight|number:3}}</td>
          <td class="text-right">{{obj.wgtPerTeu|number:2}}</td>
<!--           <td class="text-right">{{obj.wgtPerTeu|number:2}}</td>                -->
              
       </tr>
      </tbody> 
      <tbody class="dataTables-Main-Body" ng-if="isWeek" >
       <!-- <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat=" obj in displayedCollection | orderBy:'-mon8'">
        <td class="">{{obj.customerName}}</td>
         <td class="text-right">{{obj.mon1}}</td>
         <td class="text-right">{{obj.mon2}}</td>
         <td class="text-right">{{obj.mon3}}</td>
         <td class="text-right">{{obj.mon4}}</td>
         <td class="text-right">{{obj.mon5}}</td>
         <td class="text-right">{{obj.mon6}}</td>
         <td class="text-right" >{{obj.mon7}}</td>
         <td class="text-right" >{{obj.mon8}}</td>
       
         <td class="text-right">{{obj.totalTeus}}</td>  
          <td class="text-right">{{obj.totWeight|number:3}}</td>  
          <td class="text-right">{{obj.totalWeight|number:2}}</td> 
          <td class="text-right">{{obj.avgWeight|number:3}}</td>                   
               <td class="text-right">{{obj.avgWeight|number:3}}</td>
       </tr> -->
       
       <tr class="width_8" ng-repeat="  obj in displayedCollection" >
       		<td class="">{{obj.customerName}}</td>
        	<td ng-repeat=" lst in obj.weeklist track by $index" style="text-align:right;">
        		{{lst}}
        	</td>
        </tr>
      </tbody> 
     </table>
    </div>
    
    <footer class="panel-footer panel-footer-list">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   </div>
   </div>
				
		</div>
	</div>
</div>
