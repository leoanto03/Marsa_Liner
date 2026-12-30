<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  	<%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel panel-default">
   <div class="panel-body">
    <div class="table-responsive">     
     
        <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" role="grid" aria-describedby="dt_basic_info">
         <thead class="dataTables-Main-Head">
          <tr>
          <th class="sorting width_10" data-st-sort="companyName">Month</th>  
           <th class="sorting width_10" data-st-sort="companyName">Year </th>        
           <th class="sorting width_10" data-st-sort="loanRefNo">Vessel</th>
            <th class="sorting width_10" data-st-sort="loanAmount">Voyage</th>
           <th class="sorting width_10" data-st-sort="startDate">Swap Qty(teus)</th>               
           <th class="width_10 text-center table-heading" data-st-sort="endDate">Swap Amount(USD)</th>
         
          </tr>
         </thead>
         <tbody class="dataTables-Main-Body">
          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" data-ng-repeat="loan in displayedCollection">
          <td>{{loan.month}}</td>
           <td>{{loan.year}}</td>
             <td>{{loan.vessel}}</td> 
           <td>{{loan.voyage}}</td>  
           <td>{{loan.qty}}</td>
           <td>{{loan.rate}}</td>      
           
           <%--  <td class=" td-actions text-center">
            <security:authorize access="hasRole('${form_code}_${modify}')">
       <!--  <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(loan.loanCode)"></i>
        </span> -->
        </security:authorize>
		<security:authorize access="hasRole('${form_code}_${delete}')">
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(loan)"></i>
        </span>
        </security:authorize>
       </td> --%>
          </tr>
         </tbody>
        </table>
    </div> <!-- /table-responsive -->
     <footer class="panel-footer">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer>
   </div> <!-- /panel-body -->
  </div> <!-- /panel-default -->
 </div>
</div>
