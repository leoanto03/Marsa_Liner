<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
    <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
   <!-- <div class="panel-heading panel-heading-form font-bold"> 
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
      <a>Commercial</a>
    </li>
    <li>
      <a x-ui-sref="#">Captain Message</a>
    </li>
    <li>
     <a x-ui-sref="#">Search</a>
    </li>
    
   </ol> -->
  </div>
  <div class="panel-body">
   <form class="form-horizontal" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="col-sm-6 col-md-6 col-lg-6">
     
      <fieldset>
       <div class="form-group">
        <label class="col-md-4 control-label">Message Type</label>
        <div class="col-md-5">
          <select class="form-control input-sm" name="msgType" ng-model="captainMessage.msgType" >
             <option value="ALL" selected="selected">ALL</option>
             <option value="ETA">ETA</option>
             <option value="DEP">DEP</option>
             <option value="EOSP">EOSP</option>
             <option value="BUNK">BUNK</option>
             <option value="NOON">NOON</option>
             <option value="INPRT">INPRT</option>
             <option value="ATSCA">ATSEA</option>
             <option value="ANCH">ANCH</option>
            <!--<option value="EOSP">EOSP</option>-->
		   </select>
        </div>
       </div>
     <div class="form-group">
              <label class="col-md-4 control-label">From Date                
              </label>
               <div class="col-md-5">
                                                        
                               <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="captainMessage.fromDate" placeholder="dd/mm/yyyy" id="fromDate"
                                   value="{{captainMessage.fromDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>
              </div>
              </div>    
    
      </fieldset>
     </div>
      <div class="col-sm-6 col-md-6 col-lg-6">     
      <fieldset>
      <div class="form-group">
        <label class="col-md-4 control-label">Vessel</label>
        <div class="col-md-5">
          <selectivity  list="vesselList" property="captainMessage.vesselCode" id="vesselCode" ></selectivity>
       
        </div>
        </div>
        <div class="form-group">
              <label class="col-md-4 control-label">To Date              
              </label>
               <div class="col-md-5">
                                                        
                               <div class='input-group date datetimepick'>
                                 <input type="text" class="form-control" ng-model="captainMessage.toDate" placeholder="dd/mm/yyyy" id="toDate"
                                   value="{{captainMessage.toDate}}" /> <span class="input-group-addon"> <span
                                   class="glyphicon glyphicon-calendar"> </span>
                                  </span>
                                </div>
              </div>
              </div>    
      </fieldset>
     
     </div>
     
    </div>
</div>
  <div class="row text-center">
     <div class="row">
     <div id="btnRowDivId" ng-hide="true"></div>
      <div class="col-md-12 ">
      <security:authorize access="hasRole('${form_code}_${search}')">
       <button class="btn btn-success" type="button"  ng-click="onSearch(captainMessage)">
        <i class="fa fa-search"></i>
        Search
       </button>
       </security:authorize>
        <security:authorize access="hasRole('${form_code}_${export}')">
              <button  class="btn btn-primary" type="button" ng-click="exportExcel(captainMessage)">
                  <i class="fa fa-download"></i>
               Export
              </button>       
                 </security:authorize> 
       
       <!-- <button class="btn btn-success" type="button"  ng-click="exportExcel(captainMessage)">
        <i class="fa fa-download"></i>
        Export
       </button> -->
       <button type="button" class="btn btn-info" ng-click="resetCaptainMsg()">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>


<div class="wrapper-md">
 	<div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
    <%@include file="/views/layout/panel-header.jsp"%>
			<div class="panel-body float-left padding-0 col-lg-12">
				<div class="table-responsive ">
 					<table class="table table-striped table-hover dataTable no-footer width_100">
    					 <thead class="dataTables-Main-Head">
          					<tr>
	           				    <th class="width_5">
		            				<label class="i-checks m-b-none">
			            				<input type="checkbox" name="post[]" >
			             				<i></i>
		          				    </label>
	                            </th>
	           					<th class="sorting width_15" st-sort="schDateTime" ng-show="true">Period</th>
	           					<th class="sorting width_40" st-sort="toMailId" ng-show="true">To Mail Id</th>
	           					<th class="sorting width_40" st-sort="msgContent" ng-show="true">Msg. Content</th>
	           					<!-- <th class="width_05 text-center">Action</th> -->
          					</tr>
                         </thead>
                         <tbody class="dataTables-Main-Body">
          					<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="captainMsg in displayedCollection" data-ng-click="CheckboxSelect({{$index}})" >
          						<td class="width_1">
        							<label class="i-checks m-b-none">
	         							<input type="checkbox" name="post[]">
	        							<i></i>
        							</label>
      						    </td>             
          						<td>{{captainMsg.schDateTime}}</td>
          						<td>{{captainMsg.toMailId}}</td>
          						<td>{{captainMsg.msgContent}}</td>
          						
          						
          						
          						
          						<!-- <td class="width_05 td-actions text-center">
	          						<span>
	              						<i class="fa  fa-pencil text-success text" data-ng-click="edit(captainMsg.natureCode)"></i>
	             					</span>
	            					<span>
	              						<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteTdsNature(captainMsg.natureCode,$index)"></i>
	             					</span>
          						</td> -->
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