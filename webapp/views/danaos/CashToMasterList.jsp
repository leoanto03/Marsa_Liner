<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
  
    <div class="" style="border:0px solid red">
    <table class="table table-striped table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
          <tr>
           <th class="sorting width_8" st-sort="journalRefNo">Journal Ref No.</th>
           <th class="sorting width_8" st-sort="asOfDate1">Date</th>
           <th class="sorting width_9" st-sort="vesselName">Vessel</th>
           <th class="sorting width_9" st-sort="port">Port</th>
           <th class="sorting width_8" st-sort="period">Period</th>
           <th class="sorting width_9" st-sort="year">Year</th>
           <th class="sorting width_12" st-sort="exchangeRate">Ex-Rate</th>
           <th class="sorting width_12" st-sort="localAmount">Amount</th>
            <th class="sorting width_12" st-sort="jvNo">JV No.</th>
           <th class="width_8" >Action</th>
          </tr>
         </thead>
         <tbody class="dataTables-Main-Body">
          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ctm in displayedCollection">
           <td>  
        <!--  <span tooltip="{{ctm.journalRefNo}}" class="tool-tip-span font-blue text-nowrap"> -->
          <!-- <i class="text"    data-ng-click="view(ctm)"> {{ctm.journalRefNo}}</i> -->
           <span style="cursor:pointer " class="tool-tip-span font-blue text-nowrap" data-ng-click="view(ctm)">
           {{ctm.journalRefNo}}
                   <!--  <i class=" fa text"    tooltip="Approve" ></i> -->
                   </span>
        </span>
           </td>           
           <td>{{ctm.asOfDate}}</td>
           <td>{{ctm.vesselName}}</td>
           <td>{{ctm.port}}</td>
           <td>{{ctm.period}}</td>
           <td>{{ctm.year}}</td>
           <td class="text-right">{{ctm.exchangeRate}}</td>
           <td class="text-right">{{ctm.localAmount}}</td>
           <td> <span><a ng-click="printJournalVoucherDiv(ctm.jvNo)"> 
               <span tooltip="{{ctm.jvNo}}" class="tool-tip-span font-blue">{{ctm.jvNo}}</span>
               </a></span>
           </td>
           <td class="td-actions text-center ">
                  <security:authorize access="hasRole('${form_code}_${approve}')">
                  <span ng-if="ctm.jvNo=='' || ctm.jvNo==null">
                    <i class="fa fa-check  text"    tooltip="Approve" data-ng-click="approve(ctm)"></i>
                   </span>
                  </security:authorize>
           </td>
          </tr>
         </tbody>
        </table>
     <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
    </div>
  
  </div>
  </div>
  </div>